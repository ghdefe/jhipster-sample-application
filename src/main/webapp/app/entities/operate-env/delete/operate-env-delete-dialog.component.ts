import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IOperateEnv } from '../operate-env.model';
import { OperateEnvService } from '../service/operate-env.service';

@Component({
  templateUrl: './operate-env-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class OperateEnvDeleteDialogComponent {
  operateEnv?: IOperateEnv;

  protected operateEnvService = inject(OperateEnvService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.operateEnvService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
