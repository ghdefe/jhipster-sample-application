import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IResource } from 'app/entities/resource/resource.model';
import { ResourceService } from 'app/entities/resource/service/resource.service';
import { IProjectInfo } from '../project-info.model';
import { ProjectInfoService } from '../service/project-info.service';
import { ProjectInfoFormGroup, ProjectInfoFormService } from './project-info-form.service';

@Component({
  selector: 'jhi-project-info-update',
  templateUrl: './project-info-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ProjectInfoUpdateComponent implements OnInit {
  isSaving = false;
  projectInfo: IProjectInfo | null = null;

  resourcesSharedCollection: IResource[] = [];

  protected projectInfoService = inject(ProjectInfoService);
  protected projectInfoFormService = inject(ProjectInfoFormService);
  protected resourceService = inject(ResourceService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ProjectInfoFormGroup = this.projectInfoFormService.createProjectInfoFormGroup();

  compareResource = (o1: IResource | null, o2: IResource | null): boolean => this.resourceService.compareResource(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ projectInfo }) => {
      this.projectInfo = projectInfo;
      if (projectInfo) {
        this.updateForm(projectInfo);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const projectInfo = this.projectInfoFormService.getProjectInfo(this.editForm);
    if (projectInfo.id !== null) {
      this.subscribeToSaveResponse(this.projectInfoService.update(projectInfo));
    } else {
      this.subscribeToSaveResponse(this.projectInfoService.create(projectInfo));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IProjectInfo>>): void {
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

  protected updateForm(projectInfo: IProjectInfo): void {
    this.projectInfo = projectInfo;
    this.projectInfoFormService.resetForm(this.editForm, projectInfo);

    this.resourcesSharedCollection = this.resourceService.addResourceToCollectionIfMissing<IResource>(
      this.resourcesSharedCollection,
      ...(projectInfo.resources ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.resourceService
      .query()
      .pipe(map((res: HttpResponse<IResource[]>) => res.body ?? []))
      .pipe(
        map((resources: IResource[]) =>
          this.resourceService.addResourceToCollectionIfMissing<IResource>(resources, ...(this.projectInfo?.resources ?? [])),
        ),
      )
      .subscribe((resources: IResource[]) => (this.resourcesSharedCollection = resources));
  }
}
