import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IResource } from 'app/entities/resource/resource.model';
import { ResourceService } from 'app/entities/resource/service/resource.service';
import { IOperateEnv } from '../operate-env.model';
import { OperateEnvService } from '../service/operate-env.service';
import { OperateEnvFormGroup, OperateEnvFormService } from './operate-env-form.service';

@Component({
  selector: 'jhi-operate-env-update',
  templateUrl: './operate-env-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class OperateEnvUpdateComponent implements OnInit {
  isSaving = false;
  operateEnv: IOperateEnv | null = null;

  resourcesSharedCollection: IResource[] = [];

  protected operateEnvService = inject(OperateEnvService);
  protected operateEnvFormService = inject(OperateEnvFormService);
  protected resourceService = inject(ResourceService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: OperateEnvFormGroup = this.operateEnvFormService.createOperateEnvFormGroup();

  compareResource = (o1: IResource | null, o2: IResource | null): boolean => this.resourceService.compareResource(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ operateEnv }) => {
      this.operateEnv = operateEnv;
      if (operateEnv) {
        this.updateForm(operateEnv);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const operateEnv = this.operateEnvFormService.getOperateEnv(this.editForm);
    if (operateEnv.id !== null) {
      this.subscribeToSaveResponse(this.operateEnvService.update(operateEnv));
    } else {
      this.subscribeToSaveResponse(this.operateEnvService.create(operateEnv));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IOperateEnv>>): void {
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

  protected updateForm(operateEnv: IOperateEnv): void {
    this.operateEnv = operateEnv;
    this.operateEnvFormService.resetForm(this.editForm, operateEnv);

    this.resourcesSharedCollection = this.resourceService.addResourceToCollectionIfMissing<IResource>(
      this.resourcesSharedCollection,
      ...(operateEnv.resources ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.resourceService
      .query()
      .pipe(map((res: HttpResponse<IResource[]>) => res.body ?? []))
      .pipe(
        map((resources: IResource[]) =>
          this.resourceService.addResourceToCollectionIfMissing<IResource>(resources, ...(this.operateEnv?.resources ?? [])),
        ),
      )
      .subscribe((resources: IResource[]) => (this.resourcesSharedCollection = resources));
  }
}
