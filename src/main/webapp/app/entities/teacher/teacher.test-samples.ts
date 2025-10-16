import { ITeacher, NewTeacher } from './teacher.model';

export const sampleWithRequiredData: ITeacher = {
  id: 9510,
};

export const sampleWithPartialData: ITeacher = {
  id: 32226,
};

export const sampleWithFullData: ITeacher = {
  id: 30957,
  name: 'lest consequently',
  salary: 'crank because',
  type: 'carefully who',
};

export const sampleWithNewData: NewTeacher = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
