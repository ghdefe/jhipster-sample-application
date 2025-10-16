import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../project-info.test-samples';

import { ProjectInfoFormService } from './project-info-form.service';

describe('ProjectInfo Form Service', () => {
  let service: ProjectInfoFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ProjectInfoFormService);
  });

  describe('Service methods', () => {
    describe('createProjectInfoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createProjectInfoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            projectCode: expect.any(Object),
            projectName: expect.any(Object),
            projectNameZh: expect.any(Object),
            projectDescribe: expect.any(Object),
            tenantId: expect.any(Object),
            groupId: expect.any(Object),
            delFlag: expect.any(Object),
            createById: expect.any(Object),
            createByName: expect.any(Object),
            createTime: expect.any(Object),
            lastModifierId: expect.any(Object),
            lastModifierName: expect.any(Object),
            lastModifyTime: expect.any(Object),
            resources: expect.any(Object),
          }),
        );
      });

      it('passing IProjectInfo should create a new form with FormGroup', () => {
        const formGroup = service.createProjectInfoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            projectCode: expect.any(Object),
            projectName: expect.any(Object),
            projectNameZh: expect.any(Object),
            projectDescribe: expect.any(Object),
            tenantId: expect.any(Object),
            groupId: expect.any(Object),
            delFlag: expect.any(Object),
            createById: expect.any(Object),
            createByName: expect.any(Object),
            createTime: expect.any(Object),
            lastModifierId: expect.any(Object),
            lastModifierName: expect.any(Object),
            lastModifyTime: expect.any(Object),
            resources: expect.any(Object),
          }),
        );
      });
    });

    describe('getProjectInfo', () => {
      it('should return NewProjectInfo for default ProjectInfo initial value', () => {
        const formGroup = service.createProjectInfoFormGroup(sampleWithNewData);

        const projectInfo = service.getProjectInfo(formGroup) as any;

        expect(projectInfo).toMatchObject(sampleWithNewData);
      });

      it('should return NewProjectInfo for empty ProjectInfo initial value', () => {
        const formGroup = service.createProjectInfoFormGroup();

        const projectInfo = service.getProjectInfo(formGroup) as any;

        expect(projectInfo).toMatchObject({});
      });

      it('should return IProjectInfo', () => {
        const formGroup = service.createProjectInfoFormGroup(sampleWithRequiredData);

        const projectInfo = service.getProjectInfo(formGroup) as any;

        expect(projectInfo).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IProjectInfo should not enable id FormControl', () => {
        const formGroup = service.createProjectInfoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewProjectInfo should disable id FormControl', () => {
        const formGroup = service.createProjectInfoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
