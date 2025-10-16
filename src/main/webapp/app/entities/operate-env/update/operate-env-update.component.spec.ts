import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IResource } from 'app/entities/resource/resource.model';
import { ResourceService } from 'app/entities/resource/service/resource.service';
import { OperateEnvService } from '../service/operate-env.service';
import { IOperateEnv } from '../operate-env.model';
import { OperateEnvFormService } from './operate-env-form.service';

import { OperateEnvUpdateComponent } from './operate-env-update.component';

describe('OperateEnv Management Update Component', () => {
  let comp: OperateEnvUpdateComponent;
  let fixture: ComponentFixture<OperateEnvUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let operateEnvFormService: OperateEnvFormService;
  let operateEnvService: OperateEnvService;
  let resourceService: ResourceService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [OperateEnvUpdateComponent],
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
      .overrideTemplate(OperateEnvUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(OperateEnvUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    operateEnvFormService = TestBed.inject(OperateEnvFormService);
    operateEnvService = TestBed.inject(OperateEnvService);
    resourceService = TestBed.inject(ResourceService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Resource query and add missing value', () => {
      const operateEnv: IOperateEnv = { id: 2197 };
      const resources: IResource[] = [{ id: 12681 }];
      operateEnv.resources = resources;

      const resourceCollection: IResource[] = [{ id: 12681 }];
      jest.spyOn(resourceService, 'query').mockReturnValue(of(new HttpResponse({ body: resourceCollection })));
      const additionalResources = [...resources];
      const expectedCollection: IResource[] = [...additionalResources, ...resourceCollection];
      jest.spyOn(resourceService, 'addResourceToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ operateEnv });
      comp.ngOnInit();

      expect(resourceService.query).toHaveBeenCalled();
      expect(resourceService.addResourceToCollectionIfMissing).toHaveBeenCalledWith(
        resourceCollection,
        ...additionalResources.map(expect.objectContaining),
      );
      expect(comp.resourcesSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const operateEnv: IOperateEnv = { id: 2197 };
      const resource: IResource = { id: 12681 };
      operateEnv.resources = [resource];

      activatedRoute.data = of({ operateEnv });
      comp.ngOnInit();

      expect(comp.resourcesSharedCollection).toContainEqual(resource);
      expect(comp.operateEnv).toEqual(operateEnv);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IOperateEnv>>();
      const operateEnv = { id: 28097 };
      jest.spyOn(operateEnvFormService, 'getOperateEnv').mockReturnValue(operateEnv);
      jest.spyOn(operateEnvService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ operateEnv });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: operateEnv }));
      saveSubject.complete();

      // THEN
      expect(operateEnvFormService.getOperateEnv).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(operateEnvService.update).toHaveBeenCalledWith(expect.objectContaining(operateEnv));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IOperateEnv>>();
      const operateEnv = { id: 28097 };
      jest.spyOn(operateEnvFormService, 'getOperateEnv').mockReturnValue({ id: null });
      jest.spyOn(operateEnvService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ operateEnv: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: operateEnv }));
      saveSubject.complete();

      // THEN
      expect(operateEnvFormService.getOperateEnv).toHaveBeenCalled();
      expect(operateEnvService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IOperateEnv>>();
      const operateEnv = { id: 28097 };
      jest.spyOn(operateEnvService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ operateEnv });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(operateEnvService.update).toHaveBeenCalled();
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
