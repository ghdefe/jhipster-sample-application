import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import OperateEnvResolve from './route/operate-env-routing-resolve.service';

const operateEnvRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/operate-env.component').then(m => m.OperateEnvComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/operate-env-detail.component').then(m => m.OperateEnvDetailComponent),
    resolve: {
      operateEnv: OperateEnvResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/operate-env-update.component').then(m => m.OperateEnvUpdateComponent),
    resolve: {
      operateEnv: OperateEnvResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/operate-env-update.component').then(m => m.OperateEnvUpdateComponent),
    resolve: {
      operateEnv: OperateEnvResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default operateEnvRoute;
