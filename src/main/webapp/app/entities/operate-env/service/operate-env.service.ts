import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IOperateEnv, NewOperateEnv } from '../operate-env.model';

export type PartialUpdateOperateEnv = Partial<IOperateEnv> & Pick<IOperateEnv, 'id'>;

export type EntityResponseType = HttpResponse<IOperateEnv>;
export type EntityArrayResponseType = HttpResponse<IOperateEnv[]>;

@Injectable({ providedIn: 'root' })
export class OperateEnvService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/operate-envs');

  create(operateEnv: NewOperateEnv): Observable<EntityResponseType> {
    return this.http.post<IOperateEnv>(this.resourceUrl, operateEnv, { observe: 'response' });
  }

  update(operateEnv: IOperateEnv): Observable<EntityResponseType> {
    return this.http.put<IOperateEnv>(`${this.resourceUrl}/${this.getOperateEnvIdentifier(operateEnv)}`, operateEnv, {
      observe: 'response',
    });
  }

  partialUpdate(operateEnv: PartialUpdateOperateEnv): Observable<EntityResponseType> {
    return this.http.patch<IOperateEnv>(`${this.resourceUrl}/${this.getOperateEnvIdentifier(operateEnv)}`, operateEnv, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IOperateEnv>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IOperateEnv[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getOperateEnvIdentifier(operateEnv: Pick<IOperateEnv, 'id'>): number {
    return operateEnv.id;
  }

  compareOperateEnv(o1: Pick<IOperateEnv, 'id'> | null, o2: Pick<IOperateEnv, 'id'> | null): boolean {
    return o1 && o2 ? this.getOperateEnvIdentifier(o1) === this.getOperateEnvIdentifier(o2) : o1 === o2;
  }

  addOperateEnvToCollectionIfMissing<Type extends Pick<IOperateEnv, 'id'>>(
    operateEnvCollection: Type[],
    ...operateEnvsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const operateEnvs: Type[] = operateEnvsToCheck.filter(isPresent);
    if (operateEnvs.length > 0) {
      const operateEnvCollectionIdentifiers = operateEnvCollection.map(operateEnvItem => this.getOperateEnvIdentifier(operateEnvItem));
      const operateEnvsToAdd = operateEnvs.filter(operateEnvItem => {
        const operateEnvIdentifier = this.getOperateEnvIdentifier(operateEnvItem);
        if (operateEnvCollectionIdentifiers.includes(operateEnvIdentifier)) {
          return false;
        }
        operateEnvCollectionIdentifiers.push(operateEnvIdentifier);
        return true;
      });
      return [...operateEnvsToAdd, ...operateEnvCollection];
    }
    return operateEnvCollection;
  }
}
