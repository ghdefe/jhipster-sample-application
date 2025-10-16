import { IResource } from 'app/entities/resource/resource.model';

export interface IOperateEnv {
  id: number;
  name?: string | null;
  type?: string | null;
  describe?: string | null;
  resources?: Pick<IResource, 'id'>[] | null;
}

export type NewOperateEnv = Omit<IOperateEnv, 'id'> & { id: null };
