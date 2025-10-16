import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ProjectInfoResolve from './route/project-info-routing-resolve.service';

const projectInfoRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/project-info.component').then(m => m.ProjectInfoComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/project-info-detail.component').then(m => m.ProjectInfoDetailComponent),
    resolve: {
      projectInfo: ProjectInfoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/project-info-update.component').then(m => m.ProjectInfoUpdateComponent),
    resolve: {
      projectInfo: ProjectInfoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/project-info-update.component').then(m => m.ProjectInfoUpdateComponent),
    resolve: {
      projectInfo: ProjectInfoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default projectInfoRoute;
