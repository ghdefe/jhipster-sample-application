import { IProjectInfo } from 'app/entities/project-info/project-info.model';
import { IOperateEnv } from 'app/entities/operate-env/operate-env.model';

export interface IResource {
  id: number;
  name?: string | null;
  label?: string | null;
  type?: number | null;
  projectInfos?: Pick<IProjectInfo, 'id'>[] | null;
  operateEnvs?: Pick<IOperateEnv, 'id'>[] | null;
}

export type NewResource = Omit<IResource, 'id'> & { id: null };
