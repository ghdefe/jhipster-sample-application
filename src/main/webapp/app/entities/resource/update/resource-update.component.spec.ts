import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IProjectInfo } from 'app/entities/project-info/project-info.model';
import { ProjectInfoService } from 'app/entities/project-info/service/project-info.service';
import { IOperateEnv } from 'app/entities/operate-env/operate-env.model';
import { OperateEnvService } from 'app/entities/operate-env/service/operate-env.service';
import { IResource } from '../resource.model';
import { ResourceService } from '../service/resource.service';
import { ResourceFormService } from './resource-form.service';

import { ResourceUpdateComponent } from './resource-update.component';

describe('Resource Management Update Component', () => {
  let comp: ResourceUpdateComponent;
  let fixture: ComponentFixture<ResourceUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let resourceFormService: ResourceFormService;
  let resourceService: ResourceService;
  let projectInfoService: ProjectInfoService;
  let operateEnvService: OperateEnvService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [ResourceUpdateComponent],
      providers: [
        provideHttpClient(),
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(ResourceUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ResourceUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    resourceFormService = TestBed.inject(ResourceFormService);
    resourceService = TestBed.inject(ResourceService);
    projectInfoService = TestBed.inject(ProjectInfoService);
    operateEnvService = TestBed.inject(OperateEnvService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call ProjectInfo query and add missing value', () => {
      const resource: IResource = { id: 18114 };
      const projectInfos: IProjectInfo[] = [{ id: 5428 }];
      resource.projectInfos = projectInfos;

      const projectInfoCollection: IProjectInfo[] = [{ id: 5428 }];
      jest.spyOn(projectInfoService, 'query').mockReturnValue(of(new HttpResponse({ body: projectInfoCollection })));
      const additionalProjectInfos = [...projectInfos];
      const expectedCollection: IProjectInfo[] = [...additionalProjectInfos, ...projectInfoCollection];
      jest.spyOn(projectInfoService, 'addProjectInfoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ resource });
      comp.ngOnInit();

      expect(projectInfoService.query).toHaveBeenCalled();
      expect(projectInfoService.addProjectInfoToCollectionIfMissing).toHaveBeenCalledWith(
        projectInfoCollection,
        ...additionalProjectInfos.map(expect.objectContaining),
      );
      expect(comp.projectInfosSharedCollection).toEqual(expectedCollection);
    });

    it('should call OperateEnv query and add missing value', () => {
      const resource: IResource = { id: 18114 };
      const operateEnvs: IOperateEnv[] = [{ id: 28097 }];
      resource.operateEnvs = operateEnvs;

      const operateEnvCollection: IOperateEnv[] = [{ id: 28097 }];
      jest.spyOn(operateEnvService, 'query').mockReturnValue(of(new HttpResponse({ body: operateEnvCollection })));
      const additionalOperateEnvs = [...operateEnvs];
      const expectedCollection: IOperateEnv[] = [...additionalOperateEnvs, ...operateEnvCollection];
      jest.spyOn(operateEnvService, 'addOperateEnvToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ resource });
      comp.ngOnInit();

      expect(operateEnvService.query).toHaveBeenCalled();
      expect(operateEnvService.addOperateEnvToCollectionIfMissing).toHaveBeenCalledWith(
        operateEnvCollection,
        ...additionalOperateEnvs.map(expect.objectContaining),
      );
      expect(comp.operateEnvsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const resource: IResource = { id: 18114 };
      const projectInfo: IProjectInfo = { id: 5428 };
      resource.projectInfos = [projectInfo];
      const operateEnv: IOperateEnv = { id: 28097 };
      resource.operateEnvs = [operateEnv];

      activatedRoute.data = of({ resource });
      comp.ngOnInit();

      expect(comp.projectInfosSharedCollection).toContainEqual(projectInfo);
      expect(comp.operateEnvsSharedCollection).toContainEqual(operateEnv);
      expect(comp.resource).toEqual(resource);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IResource>>();
      const resource = { id: 12681 };
      jest.spyOn(resourceFormService, 'getResource').mockReturnValue(resource);
      jest.spyOn(resourceService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ resource });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: resource }));
      saveSubject.complete();

      // THEN
      expect(resourceFormService.getResource).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(resourceService.update).toHaveBeenCalledWith(expect.objectContaining(resource));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IResource>>();
      const resource = { id: 12681 };
      jest.spyOn(resourceFormService, 'getResource').mockReturnValue({ id: null });
      jest.spyOn(resourceService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ resource: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: resource }));
      saveSubject.complete();

      // THEN
      expect(resourceFormService.getResource).toHaveBeenCalled();
      expect(resourceService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IResource>>();
      const resource = { id: 12681 };
      jest.spyOn(resourceService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ resource });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(resourceService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareProjectInfo', () => {
      it('should forward to projectInfoService', () => {
        const entity = { id: 5428 };
        const entity2 = { id: 16184 };
        jest.spyOn(projectInfoService, 'compareProjectInfo');
        comp.compareProjectInfo(entity, entity2);
        expect(projectInfoService.compareProjectInfo).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareOperateEnv', () => {
      it('should forward to operateEnvService', () => {
        const entity = { id: 28097 };
        const entity2 = { id: 2197 };
        jest.spyOn(operateEnvService, 'compareOperateEnv');
        comp.compareOperateEnv(entity, entity2);
        expect(operateEnvService.compareOperateEnv).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
