import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IOperateEnv, NewOperateEnv } from '../operate-env.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IOperateEnv for edit and NewOperateEnvFormGroupInput for create.
 */
type OperateEnvFormGroupInput = IOperateEnv | PartialWithRequiredKeyOf<NewOperateEnv>;

type OperateEnvFormDefaults = Pick<NewOperateEnv, 'id' | 'resources'>;

type OperateEnvFormGroupContent = {
  id: FormControl<IOperateEnv['id'] | NewOperateEnv['id']>;
  name: FormControl<IOperateEnv['name']>;
  type: FormControl<IOperateEnv['type']>;
  describe: FormControl<IOperateEnv['describe']>;
  resources: FormControl<IOperateEnv['resources']>;
};

export type OperateEnvFormGroup = FormGroup<OperateEnvFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class OperateEnvFormService {
  createOperateEnvFormGroup(operateEnv: OperateEnvFormGroupInput = { id: null }): OperateEnvFormGroup {
    const operateEnvRawValue = {
      ...this.getFormDefaults(),
      ...operateEnv,
    };
    return new FormGroup<OperateEnvFormGroupContent>({
      id: new FormControl(
        { value: operateEnvRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      name: new FormControl(operateEnvRawValue.name),
      type: new FormControl(operateEnvRawValue.type),
      describe: new FormControl(operateEnvRawValue.describe),
      resources: new FormControl(operateEnvRawValue.resources ?? []),
    });
  }

  getOperateEnv(form: OperateEnvFormGroup): IOperateEnv | NewOperateEnv {
    return form.getRawValue() as IOperateEnv | NewOperateEnv;
  }

  resetForm(form: OperateEnvFormGroup, operateEnv: OperateEnvFormGroupInput): void {
    const operateEnvRawValue = { ...this.getFormDefaults(), ...operateEnv };
    form.reset(
      {
        ...operateEnvRawValue,
        id: { value: operateEnvRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): OperateEnvFormDefaults {
    return {
      id: null,
      resources: [],
    };
  }
}
