import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { IProjectInfo } from '../project-info.model';

@Component({
  selector: 'jhi-project-info-detail',
  templateUrl: './project-info-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatetimePipe],
})
export class ProjectInfoDetailComponent {
  projectInfo = input<IProjectInfo | null>(null);

  previousState(): void {
    window.history.back();
  }
}
