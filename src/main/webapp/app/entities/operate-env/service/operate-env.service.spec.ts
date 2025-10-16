import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IOperateEnv } from '../operate-env.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../operate-env.test-samples';

import { OperateEnvService } from './operate-env.service';

const requireRestSample: IOperateEnv = {
  ...sampleWithRequiredData,
};

describe('OperateEnv Service', () => {
  let service: OperateEnvService;
  let httpMock: HttpTestingController;
  let expectedResult: IOperateEnv | IOperateEnv[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(OperateEnvService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a OperateEnv', () => {
      const operateEnv = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(operateEnv).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a OperateEnv', () => {
      const operateEnv = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(operateEnv).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a OperateEnv', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of OperateEnv', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a OperateEnv', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addOperateEnvToCollectionIfMissing', () => {
      it('should add a OperateEnv to an empty array', () => {
        const operateEnv: IOperateEnv = sampleWithRequiredData;
        expectedResult = service.addOperateEnvToCollectionIfMissing([], operateEnv);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(operateEnv);
      });

      it('should not add a OperateEnv to an array that contains it', () => {
        const operateEnv: IOperateEnv = sampleWithRequiredData;
        const operateEnvCollection: IOperateEnv[] = [
          {
            ...operateEnv,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addOperateEnvToCollectionIfMissing(operateEnvCollection, operateEnv);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a OperateEnv to an array that doesn't contain it", () => {
        const operateEnv: IOperateEnv = sampleWithRequiredData;
        const operateEnvCollection: IOperateEnv[] = [sampleWithPartialData];
        expectedResult = service.addOperateEnvToCollectionIfMissing(operateEnvCollection, operateEnv);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(operateEnv);
      });

      it('should add only unique OperateEnv to an array', () => {
        const operateEnvArray: IOperateEnv[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const operateEnvCollection: IOperateEnv[] = [sampleWithRequiredData];
        expectedResult = service.addOperateEnvToCollectionIfMissing(operateEnvCollection, ...operateEnvArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const operateEnv: IOperateEnv = sampleWithRequiredData;
        const operateEnv2: IOperateEnv = sampleWithPartialData;
        expectedResult = service.addOperateEnvToCollectionIfMissing([], operateEnv, operateEnv2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(operateEnv);
        expect(expectedResult).toContain(operateEnv2);
      });

      it('should accept null and undefined values', () => {
        const operateEnv: IOperateEnv = sampleWithRequiredData;
        expectedResult = service.addOperateEnvToCollectionIfMissing([], null, operateEnv, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(operateEnv);
      });

      it('should return initial array if no OperateEnv is added', () => {
        const operateEnvCollection: IOperateEnv[] = [sampleWithRequiredData];
        expectedResult = service.addOperateEnvToCollectionIfMissing(operateEnvCollection, undefined, null);
        expect(expectedResult).toEqual(operateEnvCollection);
      });
    });

    describe('compareOperateEnv', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareOperateEnv(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 28097 };
        const entity2 = null;

        const compareResult1 = service.compareOperateEnv(entity1, entity2);
        const compareResult2 = service.compareOperateEnv(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 28097 };
        const entity2 = { id: 2197 };

        const compareResult1 = service.compareOperateEnv(entity1, entity2);
        const compareResult2 = service.compareOperateEnv(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 28097 };
        const entity2 = { id: 28097 };

        const compareResult1 = service.compareOperateEnv(entity1, entity2);
        const compareResult2 = service.compareOperateEnv(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
