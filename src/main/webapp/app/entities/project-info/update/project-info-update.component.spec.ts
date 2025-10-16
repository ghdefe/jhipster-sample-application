import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IResource } from 'app/entities/resource/resource.model';
import { ResourceService } from 'app/entities/resource/service/resource.service';
import { ProjectInfoService } from '../service/project-info.service';
import { IProjectInfo } from '../project-info.model';
import { ProjectInfoFormService } from './project-info-form.service';

import { ProjectInfoUpdateComponent } from './project-info-update.component';

describe('ProjectInfo Management Update Component', () => {
  let comp: ProjectInfoUpdateComponent;
  let fixture: ComponentFixture<ProjectInfoUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let projectInfoFormService: ProjectInfoFormService;
  let projectInfoService: ProjectInfoService;
  let resourceService: ResourceService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [ProjectInfoUpdateComponent],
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
      .overrideTemplate(ProjectInfoUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ProjectInfoUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    projectInfoFormService = TestBed.inject(ProjectInfoFormService);
    projectInfoService = TestBed.inject(ProjectInfoService);
    resourceService = TestBed.inject(ResourceService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Resource query and add missing value', () => {
      const projectInfo: IProjectInfo = { id: 16184 };
      const resources: IResource[] = [{ id: 12681 }];
      projectInfo.resources = resources;

      const resourceCollection: IResource[] = [{ id: 12681 }];
      jest.spyOn(resourceService, 'query').mockReturnValue(of(new HttpResponse({ body: resourceCollection })));
      const additionalResources = [...resources];
      const expectedCollection: IResource[] = [...additionalResources, ...resourceCollection];
      jest.spyOn(resourceService, 'addResourceToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ projectInfo });
      comp.ngOnInit();

      expect(resourceService.query).toHaveBeenCalled();
      expect(resourceService.addResourceToCollectionIfMissing).toHaveBeenCalledWith(
        resourceCollection,
        ...additionalResources.map(expect.objectContaining),
      );
      expect(comp.resourcesSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const projectInfo: IProjectInfo = { id: 16184 };
      const resource: IResource = { id: 12681 };
      projectInfo.resources = [resource];

      activatedRoute.data = of({ projectInfo });
      comp.ngOnInit();

      expect(comp.resourcesSharedCollection).toContainEqual(resource);
      expect(comp.projectInfo).toEqual(projectInfo);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IProjectInfo>>();
      const projectInfo = { id: 5428 };
      jest.spyOn(projectInfoFormService, 'getProjectInfo').mockReturnValue(projectInfo);
      jest.spyOn(projectInfoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ projectInfo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: projectInfo }));
      saveSubject.complete();

      // THEN
      expect(projectInfoFormService.getProjectInfo).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(projectInfoService.update).toHaveBeenCalledWith(expect.objectContaining(projectInfo));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IProjectInfo>>();
      const projectInfo = { id: 5428 };
      jest.spyOn(projectInfoFormService, 'getProjectInfo').mockReturnValue({ id: null });
      jest.spyOn(projectInfoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ projectInfo: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: projectInfo }));
      saveSubject.complete();

      // THEN
      expect(projectInfoFormService.getProjectInfo).toHaveBeenCalled();
      expect(projectInfoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IProjectInfo>>();
      const projectInfo = { id: 5428 };
      jest.spyOn(projectInfoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ projectInfo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(projectInfoService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareResource', () => {
      it('should forward to resourceService', () => {
        const entity = { id: 12681 };
        const entity2 = { id: 18114 };
        jest.spyOn(resourceService, 'compareResource');
        comp.compareResource(entity, entity2);
        expect(resourceService.compareResource).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
