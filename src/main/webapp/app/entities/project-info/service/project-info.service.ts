import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IProjectInfo, NewProjectInfo } from '../project-info.model';

export type PartialUpdateProjectInfo = Partial<IProjectInfo> & Pick<IProjectInfo, 'id'>;

type RestOf<T extends IProjectInfo | NewProjectInfo> = Omit<T, 'createTime' | 'lastModifyTime'> & {
  createTime?: string | null;
  lastModifyTime?: string | null;
};

export type RestProjectInfo = RestOf<IProjectInfo>;

export type NewRestProjectInfo = RestOf<NewProjectInfo>;

export type PartialUpdateRestProjectInfo = RestOf<PartialUpdateProjectInfo>;

export type EntityResponseType = HttpResponse<IProjectInfo>;
export type EntityArrayResponseType = HttpResponse<IProjectInfo[]>;

@Injectable({ providedIn: 'root' })
export class ProjectInfoService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/project-infos');

  create(projectInfo: NewProjectInfo): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(projectInfo);
    return this.http
      .post<RestProjectInfo>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(projectInfo: IProjectInfo): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(projectInfo);
    return this.http
      .put<RestProjectInfo>(`${this.resourceUrl}/${this.getProjectInfoIdentifier(projectInfo)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(projectInfo: PartialUpdateProjectInfo): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(projectInfo);
    return this.http
      .patch<RestProjectInfo>(`${this.resourceUrl}/${this.getProjectInfoIdentifier(projectInfo)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestProjectInfo>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestProjectInfo[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getProjectInfoIdentifier(projectInfo: Pick<IProjectInfo, 'id'>): number {
    return projectInfo.id;
  }

  compareProjectInfo(o1: Pick<IProjectInfo, 'id'> | null, o2: Pick<IProjectInfo, 'id'> | null): boolean {
    return o1 && o2 ? this.getProjectInfoIdentifier(o1) === this.getProjectInfoIdentifier(o2) : o1 === o2;
  }

  addProjectInfoToCollectionIfMissing<Type extends Pick<IProjectInfo, 'id'>>(
    projectInfoCollection: Type[],
    ...projectInfosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const projectInfos: Type[] = projectInfosToCheck.filter(isPresent);
    if (projectInfos.length > 0) {
      const projectInfoCollectionIdentifiers = projectInfoCollection.map(projectInfoItem => this.getProjectInfoIdentifier(projectInfoItem));
      const projectInfosToAdd = projectInfos.filter(projectInfoItem => {
        const projectInfoIdentifier = this.getProjectInfoIdentifier(projectInfoItem);
        if (projectInfoCollectionIdentifiers.includes(projectInfoIdentifier)) {
          return false;
        }
        projectInfoCollectionIdentifiers.push(projectInfoIdentifier);
        return true;
      });
      return [...projectInfosToAdd, ...projectInfoCollection];
    }
    return projectInfoCollection;
  }

  protected convertDateFromClient<T extends IProjectInfo | NewProjectInfo | PartialUpdateProjectInfo>(projectInfo: T): RestOf<T> {
    return {
      ...projectInfo,
      createTime: projectInfo.createTime?.toJSON() ?? null,
      lastModifyTime: projectInfo.lastModifyTime?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restProjectInfo: RestProjectInfo): IProjectInfo {
    return {
      ...restProjectInfo,
      createTime: restProjectInfo.createTime ? dayjs(restProjectInfo.createTime) : undefined,
      lastModifyTime: restProjectInfo.lastModifyTime ? dayjs(restProjectInfo.lastModifyTime) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestProjectInfo>): HttpResponse<IProjectInfo> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestProjectInfo[]>): HttpResponse<IProjectInfo[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
