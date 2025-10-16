import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IProjectInfo } from '../project-info.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../project-info.test-samples';

import { ProjectInfoService, RestProjectInfo } from './project-info.service';

const requireRestSample: RestProjectInfo = {
  ...sampleWithRequiredData,
  createTime: sampleWithRequiredData.createTime?.toJSON(),
  lastModifyTime: sampleWithRequiredData.lastModifyTime?.toJSON(),
};

describe('ProjectInfo Service', () => {
  let service: ProjectInfoService;
  let httpMock: HttpTestingController;
  let expectedResult: IProjectInfo | IProjectInfo[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(ProjectInfoService);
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

    it('should create a ProjectInfo', () => {
      const projectInfo = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(projectInfo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ProjectInfo', () => {
      const projectInfo = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(projectInfo).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ProjectInfo', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ProjectInfo', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ProjectInfo', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addProjectInfoToCollectionIfMissing', () => {
      it('should add a ProjectInfo to an empty array', () => {
        const projectInfo: IProjectInfo = sampleWithRequiredData;
        expectedResult = service.addProjectInfoToCollectionIfMissing([], projectInfo);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(projectInfo);
      });

      it('should not add a ProjectInfo to an array that contains it', () => {
        const projectInfo: IProjectInfo = sampleWithRequiredData;
        const projectInfoCollection: IProjectInfo[] = [
          {
            ...projectInfo,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addProjectInfoToCollectionIfMissing(projectInfoCollection, projectInfo);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ProjectInfo to an array that doesn't contain it", () => {
        const projectInfo: IProjectInfo = sampleWithRequiredData;
        const projectInfoCollection: IProjectInfo[] = [sampleWithPartialData];
        expectedResult = service.addProjectInfoToCollectionIfMissing(projectInfoCollection, projectInfo);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(projectInfo);
      });

      it('should add only unique ProjectInfo to an array', () => {
        const projectInfoArray: IProjectInfo[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const projectInfoCollection: IProjectInfo[] = [sampleWithRequiredData];
        expectedResult = service.addProjectInfoToCollectionIfMissing(projectInfoCollection, ...projectInfoArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const projectInfo: IProjectInfo = sampleWithRequiredData;
        const projectInfo2: IProjectInfo = sampleWithPartialData;
        expectedResult = service.addProjectInfoToCollectionIfMissing([], projectInfo, projectInfo2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(projectInfo);
        expect(expectedResult).toContain(projectInfo2);
      });

      it('should accept null and undefined values', () => {
        const projectInfo: IProjectInfo = sampleWithRequiredData;
        expectedResult = service.addProjectInfoToCollectionIfMissing([], null, projectInfo, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(projectInfo);
      });

      it('should return initial array if no ProjectInfo is added', () => {
        const projectInfoCollection: IProjectInfo[] = [sampleWithRequiredData];
        expectedResult = service.addProjectInfoToCollectionIfMissing(projectInfoCollection, undefined, null);
        expect(expectedResult).toEqual(projectInfoCollection);
      });
    });

    describe('compareProjectInfo', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareProjectInfo(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 5428 };
        const entity2 = null;

        const compareResult1 = service.compareProjectInfo(entity1, entity2);
        const compareResult2 = service.compareProjectInfo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 5428 };
        const entity2 = { id: 16184 };

        const compareResult1 = service.compareProjectInfo(entity1, entity2);
        const compareResult2 = service.compareProjectInfo(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 5428 };
        const entity2 = { id: 5428 };

        const compareResult1 = service.compareProjectInfo(entity1, entity2);
        const compareResult2 = service.compareProjectInfo(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
