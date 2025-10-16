import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'authority',
    data: { pageTitle: 'jhipsterSampleApplicationApp.adminAuthority.home.title' },
    loadChildren: () => import('./admin/authority/authority.routes'),
  },
  {
    path: 'project-info',
    data: { pageTitle: 'jhipsterSampleApplicationApp.projectInfo.home.title' },
    loadChildren: () => import('./project-info/project-info.routes'),
  },
  {
    path: 'resource',
    data: { pageTitle: 'jhipsterSampleApplicationApp.resource.home.title' },
    loadChildren: () => import('./resource/resource.routes'),
  },
  {
    path: 'operate-env',
    data: { pageTitle: 'jhipsterSampleApplicationApp.operateEnv.home.title' },
    loadChildren: () => import('./operate-env/operate-env.routes'),
  },
  {
    path: 'teacher',
    data: { pageTitle: 'jhipsterSampleApplicationApp.teacher.home.title' },
    loadChildren: () => import('./teacher/teacher.routes'),
  },
  {
    path: 'student',
    data: { pageTitle: 'jhipsterSampleApplicationApp.student.home.title' },
    loadChildren: () => import('./student/student.routes'),
  },
  /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
];

export default routes;
