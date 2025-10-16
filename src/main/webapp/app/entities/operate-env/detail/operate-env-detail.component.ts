import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IOperateEnv } from '../operate-env.model';

@Component({
  selector: 'jhi-operate-env-detail',
  templateUrl: './operate-env-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class OperateEnvDetailComponent {
  operateEnv = input<IOperateEnv | null>(null);

  previousState(): void {
    window.history.back();
  }
}
