package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.StudentTestSamples.*;
import static com.mycompany.myapp.domain.TeacherTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TeacherTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Teacher.class);
        Teacher teacher1 = getTeacherSample1();
        Teacher teacher2 = new Teacher();
        assertThat(teacher1).isNotEqualTo(teacher2);

        teacher2.setId(teacher1.getId());
        assertThat(teacher1).isEqualTo(teacher2);

        teacher2 = getTeacherSample2();
        assertThat(teacher1).isNotEqualTo(teacher2);
    }

    @Test
    void studentTest() {
        Teacher teacher = getTeacherRandomSampleGenerator();
        Student studentBack = getStudentRandomSampleGenerator();

        teacher.addStudent(studentBack);
        assertThat(teacher.getStudents()).containsOnly(studentBack);
        assertThat(studentBack.getTeacher()).isEqualTo(teacher);

        teacher.removeStudent(studentBack);
        assertThat(teacher.getStudents()).doesNotContain(studentBack);
        assertThat(studentBack.getTeacher()).isNull();

        teacher.students(new HashSet<>(Set.of(studentBack)));
        assertThat(teacher.getStudents()).containsOnly(studentBack);
        assertThat(studentBack.getTeacher()).isEqualTo(teacher);

        teacher.setStudents(new HashSet<>());
        assertThat(teacher.getStudents()).doesNotContain(studentBack);
        assertThat(studentBack.getTeacher()).isNull();
    }
}
