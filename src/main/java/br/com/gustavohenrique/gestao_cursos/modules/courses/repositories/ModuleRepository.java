package br.com.gustavohenrique.gestao_cursos.modules.courses.repositories;

import br.com.gustavohenrique.gestao_cursos.modules.courses.entities.ModuleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ModuleRepository extends JpaRepository<ModuleEntity, UUID> {

    Optional<ModuleEntity> findByCourseIdAndOrder(UUID courseId, Integer order);
    Optional<ModuleEntity> findByCourseIdAndTitle(UUID courseId,  String title);
}
