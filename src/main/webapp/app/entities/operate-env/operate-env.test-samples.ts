import { IOperateEnv, NewOperateEnv } from './operate-env.model';

export const sampleWithRequiredData: IOperateEnv = {
  id: 13615,
};

export const sampleWithPartialData: IOperateEnv = {
  id: 11896,
  type: 'really trash provided',
  describe: 'yowza what inspection',
};

export const sampleWithFullData: IOperateEnv = {
  id: 10260,
  name: 'avalanche um',
  type: 'ha zowie',
  describe: 'vainly ha',
};

export const sampleWithNewData: NewOperateEnv = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
