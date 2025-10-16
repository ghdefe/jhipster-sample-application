import { ITeacher } from 'app/entities/teacher/teacher.model';

export interface IStudent {
  id: number;
  name?: string | null;
  score?: number | null;
  teacher?: Pick<ITeacher, 'id'> | null;
}

export type NewStudent = Omit<IStudent, 'id'> & { id: null };
