import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IOperateEnv } from '../operate-env.model';
import { OperateEnvService } from '../service/operate-env.service';

const operateEnvResolve = (route: ActivatedRouteSnapshot): Observable<null | IOperateEnv> => {
  const id = route.params.id;
  if (id) {
    return inject(OperateEnvService)
      .find(id)
      .pipe(
        mergeMap((operateEnv: HttpResponse<IOperateEnv>) => {
          if (operateEnv.body) {
            return of(operateEnv.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default operateEnvResolve;
