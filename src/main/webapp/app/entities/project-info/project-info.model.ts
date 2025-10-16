import dayjs from 'dayjs/esm';
import { IResource } from 'app/entities/resource/resource.model';

export interface IProjectInfo {
  id: number;
  projectCode?: string | null;
  projectName?: string | null;
  projectNameZh?: string | null;
  projectDescribe?: string | null;
  tenantId?: number | null;
  groupId?: number | null;
  delFlag?: number | null;
  createById?: string | null;
  createByName?: string | null;
  createTime?: dayjs.Dayjs | null;
  lastModifierId?: string | null;
  lastModifierName?: string | null;
  lastModifyTime?: dayjs.Dayjs | null;
  resources?: Pick<IResource, 'id'>[] | null;
}

export type NewProjectInfo = Omit<IProjectInfo, 'id'> & { id: null };
