package br.com.gustavohenrique.gestao_cursos.modules.students.useCases;

import br.com.gustavohenrique.gestao_cursos.modules.courses.repositories.CourseRepository;
import br.com.gustavohenrique.gestao_cursos.modules.students.EnrollmentRepository;
import br.com.gustavohenrique.gestao_cursos.modules.students.entities.EnrollmentEntity;
import br.com.gustavohenrique.gestao_cursos.modules.users.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateEnrollmentUseCase {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public UUID execute(UUID courseId, UUID studentId) throws Exception {
        var student = this.userRepository.findById(studentId);

        if (student.isEmpty()) {
            throw new Exception("Aluno incorreto!");
        }

        var course = this.courseRepository.findById(courseId);

        if (course.isEmpty()) {
            throw new Exception("Curso incorreto!");
        }
        var enrollement = this.enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId);

        if (enrollement.isPresent()) {
            throw new Exception("Já existe uma inscrição para este curso!");
        }

        var enrollmentEntity = EnrollmentEntity.builder().courseId(courseId).studentId(studentId).build();
        enrollmentEntity = this.enrollmentRepository.save(enrollmentEntity);
        return enrollmentEntity.getId();
    }
}
