import { IResource, NewResource } from './resource.model';

export const sampleWithRequiredData: IResource = {
  id: 17887,
};

export const sampleWithPartialData: IResource = {
  id: 9869,
  name: 'besides noxious',
  label: 'loftily outside',
  type: 12300,
};

export const sampleWithFullData: IResource = {
  id: 12771,
  name: 'pneumonia',
  label: 'whoever',
  type: 17763,
};

export const sampleWithNewData: NewResource = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
