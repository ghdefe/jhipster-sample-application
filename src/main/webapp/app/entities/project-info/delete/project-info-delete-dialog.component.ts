import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IProjectInfo } from '../project-info.model';
import { ProjectInfoService } from '../service/project-info.service';

@Component({
  templateUrl: './project-info-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class ProjectInfoDeleteDialogComponent {
  projectInfo?: IProjectInfo;

  protected projectInfoService = inject(ProjectInfoService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.projectInfoService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
