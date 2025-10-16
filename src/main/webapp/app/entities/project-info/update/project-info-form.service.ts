import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IProjectInfo, NewProjectInfo } from '../project-info.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IProjectInfo for edit and NewProjectInfoFormGroupInput for create.
 */
type ProjectInfoFormGroupInput = IProjectInfo | PartialWithRequiredKeyOf<NewProjectInfo>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IProjectInfo | NewProjectInfo> = Omit<T, 'createTime' | 'lastModifyTime'> & {
  createTime?: string | null;
  lastModifyTime?: string | null;
};

type ProjectInfoFormRawValue = FormValueOf<IProjectInfo>;

type NewProjectInfoFormRawValue = FormValueOf<NewProjectInfo>;

type ProjectInfoFormDefaults = Pick<NewProjectInfo, 'id' | 'createTime' | 'lastModifyTime' | 'resources'>;

type ProjectInfoFormGroupContent = {
  id: FormControl<ProjectInfoFormRawValue['id'] | NewProjectInfo['id']>;
  projectCode: FormControl<ProjectInfoFormRawValue['projectCode']>;
  projectName: FormControl<ProjectInfoFormRawValue['projectName']>;
  projectNameZh: FormControl<ProjectInfoFormRawValue['projectNameZh']>;
  projectDescribe: FormControl<ProjectInfoFormRawValue['projectDescribe']>;
  tenantId: FormControl<ProjectInfoFormRawValue['tenantId']>;
  groupId: FormControl<ProjectInfoFormRawValue['groupId']>;
  delFlag: FormControl<ProjectInfoFormRawValue['delFlag']>;
  createById: FormControl<ProjectInfoFormRawValue['createById']>;
  createByName: FormControl<ProjectInfoFormRawValue['createByName']>;
  createTime: FormControl<ProjectInfoFormRawValue['createTime']>;
  lastModifierId: FormControl<ProjectInfoFormRawValue['lastModifierId']>;
  lastModifierName: FormControl<ProjectInfoFormRawValue['lastModifierName']>;
  lastModifyTime: FormControl<ProjectInfoFormRawValue['lastModifyTime']>;
  resources: FormControl<ProjectInfoFormRawValue['resources']>;
};

export type ProjectInfoFormGroup = FormGroup<ProjectInfoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ProjectInfoFormService {
  createProjectInfoFormGroup(projectInfo: ProjectInfoFormGroupInput = { id: null }): ProjectInfoFormGroup {
    const projectInfoRawValue = this.convertProjectInfoToProjectInfoRawValue({
      ...this.getFormDefaults(),
      ...projectInfo,
    });
    return new FormGroup<ProjectInfoFormGroupContent>({
      id: new FormControl(
        { value: projectInfoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      projectCode: new FormControl(projectInfoRawValue.projectCode, {
        validators: [Validators.required, Validators.maxLength(200)],
      }),
      projectName: new FormControl(projectInfoRawValue.projectName, {
        validators: [Validators.required, Validators.maxLength(50)],
      }),
      projectNameZh: new FormControl(projectInfoRawValue.projectNameZh, {
        validators: [Validators.maxLength(200)],
      }),
      projectDescribe: new FormControl(projectInfoRawValue.projectDescribe, {
        validators: [Validators.maxLength(2000)],
      }),
      tenantId: new FormControl(projectInfoRawValue.tenantId),
      groupId: new FormControl(projectInfoRawValue.groupId),
      delFlag: new FormControl(projectInfoRawValue.delFlag),
      createById: new FormControl(projectInfoRawValue.createById, {
        validators: [Validators.maxLength(40)],
      }),
      createByName: new FormControl(projectInfoRawValue.createByName, {
        validators: [Validators.maxLength(40)],
      }),
      createTime: new FormControl(projectInfoRawValue.createTime),
      lastModifierId: new FormControl(projectInfoRawValue.lastModifierId, {
        validators: [Validators.maxLength(40)],
      }),
      lastModifierName: new FormControl(projectInfoRawValue.lastModifierName, {
        validators: [Validators.maxLength(40)],
      }),
      lastModifyTime: new FormControl(projectInfoRawValue.lastModifyTime),
      resources: new FormControl(projectInfoRawValue.resources ?? []),
    });
  }

  getProjectInfo(form: ProjectInfoFormGroup): IProjectInfo | NewProjectInfo {
    return this.convertProjectInfoRawValueToProjectInfo(form.getRawValue() as ProjectInfoFormRawValue | NewProjectInfoFormRawValue);
  }

  resetForm(form: ProjectInfoFormGroup, projectInfo: ProjectInfoFormGroupInput): void {
    const projectInfoRawValue = this.convertProjectInfoToProjectInfoRawValue({ ...this.getFormDefaults(), ...projectInfo });
    form.reset(
      {
        ...projectInfoRawValue,
        id: { value: projectInfoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ProjectInfoFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      createTime: currentTime,
      lastModifyTime: currentTime,
      resources: [],
    };
  }

  private convertProjectInfoRawValueToProjectInfo(
    rawProjectInfo: ProjectInfoFormRawValue | NewProjectInfoFormRawValue,
  ): IProjectInfo | NewProjectInfo {
    return {
      ...rawProjectInfo,
      createTime: dayjs(rawProjectInfo.createTime, DATE_TIME_FORMAT),
      lastModifyTime: dayjs(rawProjectInfo.lastModifyTime, DATE_TIME_FORMAT),
    };
  }

  private convertProjectInfoToProjectInfoRawValue(
    projectInfo: IProjectInfo | (Partial<NewProjectInfo> & ProjectInfoFormDefaults),
  ): ProjectInfoFormRawValue | PartialWithRequiredKeyOf<NewProjectInfoFormRawValue> {
    return {
      ...projectInfo,
      createTime: projectInfo.createTime ? projectInfo.createTime.format(DATE_TIME_FORMAT) : undefined,
      lastModifyTime: projectInfo.lastModifyTime ? projectInfo.lastModifyTime.format(DATE_TIME_FORMAT) : undefined,
      resources: projectInfo.resources ?? [],
    };
  }
}
