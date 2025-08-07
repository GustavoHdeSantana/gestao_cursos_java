package br.com.gustavohenrique.gestao_cursos.modules.students;

import br.com.gustavohenrique.gestao_cursos.modules.students.entities.EnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EnrollmentRepository extends JpaRepository<EnrollmentEntity, UUID> {

    Optional<EnrollmentEntity> findByStudentIdAndCourseId(UUID studentId, UUID courseId);
}
