import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IProjectInfo } from 'app/entities/project-info/project-info.model';
import { ProjectInfoService } from 'app/entities/project-info/service/project-info.service';
import { IOperateEnv } from 'app/entities/operate-env/operate-env.model';
import { OperateEnvService } from 'app/entities/operate-env/service/operate-env.service';
import { ResourceService } from '../service/resource.service';
import { IResource } from '../resource.model';
import { ResourceFormGroup, ResourceFormService } from './resource-form.service';

@Component({
  selector: 'jhi-resource-update',
  templateUrl: './resource-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ResourceUpdateComponent implements OnInit {
  isSaving = false;
  resource: IResource | null = null;

  projectInfosSharedCollection: IProjectInfo[] = [];
  operateEnvsSharedCollection: IOperateEnv[] = [];

  protected resourceService = inject(ResourceService);
  protected resourceFormService = inject(ResourceFormService);
  protected projectInfoService = inject(ProjectInfoService);
  protected operateEnvService = inject(OperateEnvService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ResourceFormGroup = this.resourceFormService.createResourceFormGroup();

  compareProjectInfo = (o1: IProjectInfo | null, o2: IProjectInfo | null): boolean => this.projectInfoService.compareProjectInfo(o1, o2);

  compareOperateEnv = (o1: IOperateEnv | null, o2: IOperateEnv | null): boolean => this.operateEnvService.compareOperateEnv(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ resource }) => {
      this.resource = resource;
      if (resource) {
        this.updateForm(resource);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const resource = this.resourceFormService.getResource(this.editForm);
    if (resource.id !== null) {
      this.subscribeToSaveResponse(this.resourceService.update(resource));
    } else {
      this.subscribeToSaveResponse(this.resourceService.create(resource));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IResource>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(resource: IResource): void {
    this.resource = resource;
    this.resourceFormService.resetForm(this.editForm, resource);

    this.projectInfosSharedCollection = this.projectInfoService.addProjectInfoToCollectionIfMissing<IProjectInfo>(
      this.projectInfosSharedCollection,
      ...(resource.projectInfos ?? []),
    );
    this.operateEnvsSharedCollection = this.operateEnvService.addOperateEnvToCollectionIfMissing<IOperateEnv>(
      this.operateEnvsSharedCollection,
      ...(resource.operateEnvs ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.projectInfoService
      .query()
      .pipe(map((res: HttpResponse<IProjectInfo[]>) => res.body ?? []))
      .pipe(
        map((projectInfos: IProjectInfo[]) =>
          this.projectInfoService.addProjectInfoToCollectionIfMissing<IProjectInfo>(projectInfos, ...(this.resource?.projectInfos ?? [])),
        ),
      )
      .subscribe((projectInfos: IProjectInfo[]) => (this.projectInfosSharedCollection = projectInfos));

    this.operateEnvService
      .query()
      .pipe(map((res: HttpResponse<IOperateEnv[]>) => res.body ?? []))
      .pipe(
        map((operateEnvs: IOperateEnv[]) =>
          this.operateEnvService.addOperateEnvToCollectionIfMissing<IOperateEnv>(operateEnvs, ...(this.resource?.operateEnvs ?? [])),
        ),
      )
      .subscribe((operateEnvs: IOperateEnv[]) => (this.operateEnvsSharedCollection = operateEnvs));
  }
}
