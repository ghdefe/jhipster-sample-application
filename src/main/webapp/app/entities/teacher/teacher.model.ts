export interface ITeacher {
  id: number;
  name?: string | null;
  salary?: string | null;
  type?: string | null;
}

export type NewTeacher = Omit<ITeacher, 'id'> & { id: null };
