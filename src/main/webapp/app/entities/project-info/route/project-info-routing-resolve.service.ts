import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IProjectInfo } from '../project-info.model';
import { ProjectInfoService } from '../service/project-info.service';

const projectInfoResolve = (route: ActivatedRouteSnapshot): Observable<null | IProjectInfo> => {
  const id = route.params.id;
  if (id) {
    return inject(ProjectInfoService)
      .find(id)
      .pipe(
        mergeMap((projectInfo: HttpResponse<IProjectInfo>) => {
          if (projectInfo.body) {
            return of(projectInfo.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default projectInfoResolve;
