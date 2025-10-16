import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { OperateEnvDetailComponent } from './operate-env-detail.component';

describe('OperateEnv Management Detail Component', () => {
  let comp: OperateEnvDetailComponent;
  let fixture: ComponentFixture<OperateEnvDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [OperateEnvDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./operate-env-detail.component').then(m => m.OperateEnvDetailComponent),
              resolve: { operateEnv: () => of({ id: 28097 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(OperateEnvDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(OperateEnvDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load operateEnv on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', OperateEnvDetailComponent);

      // THEN
      expect(instance.operateEnv()).toEqual(expect.objectContaining({ id: 28097 }));
    });
  });

  describe('PreviousState', () => {
    it('should navigate to previous state', () => {
      jest.spyOn(window.history, 'back');
      comp.previousState();
      expect(window.history.back).toHaveBeenCalled();
    });
  });
});
