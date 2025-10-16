import dayjs from 'dayjs/esm';

import { IProjectInfo, NewProjectInfo } from './project-info.model';

export const sampleWithRequiredData: IProjectInfo = {
  id: 550,
  projectCode: 'likewise',
  projectName: 'mortar shameless foretell',
};

export const sampleWithPartialData: IProjectInfo = {
  id: 16216,
  projectCode: 'inasmuch since twist',
  projectName: 'finger',
  projectNameZh: 'floodlight mixed',
  projectDescribe: 'backburn tune-up',
  delFlag: 24149,
  createByName: 'circa',
  lastModifierName: 'woot dead',
  lastModifyTime: dayjs('2025-10-15T21:18'),
};

export const sampleWithFullData: IProjectInfo = {
  id: 30687,
  projectCode: 'excellent creak',
  projectName: 'precious or huzzah',
  projectNameZh: 'wrong psst faint',
  projectDescribe: 'and sate boo',
  tenantId: 18069,
  groupId: 11898,
  delFlag: 28900,
  createById: 'knitting obesity how',
  createByName: 'valley ouch',
  createTime: dayjs('2025-10-15T15:09'),
  lastModifierId: 'long-term pish',
  lastModifierName: 'within the near',
  lastModifyTime: dayjs('2025-10-15T23:57'),
};

export const sampleWithNewData: NewProjectInfo = {
  projectCode: 'yahoo however',
  projectName: 'ew leap aha',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
