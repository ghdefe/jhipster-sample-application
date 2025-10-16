package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.Student;
import com.mycompany.myapp.domain.Teacher;
import com.mycompany.myapp.service.dto.StudentDTO;
import com.mycompany.myapp.service.dto.TeacherDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Student} and its DTO {@link StudentDTO}.
 */
@Mapper(componentModel = "spring")
public interface StudentMapper extends EntityMapper<StudentDTO, Student> {
    @Mapping(target = "teacher", source = "teacher", qualifiedByName = "teacherId")
    StudentDTO toDto(Student s);

    @Named("teacherId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TeacherDTO toDtoTeacherId(Teacher teacher);
}
