import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../operate-env.test-samples';

import { OperateEnvFormService } from './operate-env-form.service';

describe('OperateEnv Form Service', () => {
  let service: OperateEnvFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(OperateEnvFormService);
  });

  describe('Service methods', () => {
    describe('createOperateEnvFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createOperateEnvFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            type: expect.any(Object),
            describe: expect.any(Object),
            resources: expect.any(Object),
          }),
        );
      });

      it('passing IOperateEnv should create a new form with FormGroup', () => {
        const formGroup = service.createOperateEnvFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            type: expect.any(Object),
            describe: expect.any(Object),
            resources: expect.any(Object),
          }),
        );
      });
    });

    describe('getOperateEnv', () => {
      it('should return NewOperateEnv for default OperateEnv initial value', () => {
        const formGroup = service.createOperateEnvFormGroup(sampleWithNewData);

        const operateEnv = service.getOperateEnv(formGroup) as any;

        expect(operateEnv).toMatchObject(sampleWithNewData);
      });

      it('should return NewOperateEnv for empty OperateEnv initial value', () => {
        const formGroup = service.createOperateEnvFormGroup();

        const operateEnv = service.getOperateEnv(formGroup) as any;

        expect(operateEnv).toMatchObject({});
      });

      it('should return IOperateEnv', () => {
        const formGroup = service.createOperateEnvFormGroup(sampleWithRequiredData);

        const operateEnv = service.getOperateEnv(formGroup) as any;

        expect(operateEnv).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IOperateEnv should not enable id FormControl', () => {
        const formGroup = service.createOperateEnvFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewOperateEnv should disable id FormControl', () => {
        const formGroup = service.createOperateEnvFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
