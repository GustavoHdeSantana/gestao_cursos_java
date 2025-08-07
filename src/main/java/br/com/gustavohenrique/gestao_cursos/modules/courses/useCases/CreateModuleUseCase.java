package br.com.gustavohenrique.gestao_cursos.modules.courses.useCases;

import br.com.gustavohenrique.gestao_cursos.exceptions.ForbiddenException;
import br.com.gustavohenrique.gestao_cursos.modules.courses.entities.ModuleEntity;
import br.com.gustavohenrique.gestao_cursos.modules.courses.repositories.CourseRepository;
import br.com.gustavohenrique.gestao_cursos.modules.courses.dto.CreateModuleRequest;
import br.com.gustavohenrique.gestao_cursos.modules.courses.repositories.ModuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateModuleUseCase {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    public UUID execute(CreateModuleRequest createModuleRequest, UUID instructorId) throws Exception {
        var course = this.courseRepository.findById(createModuleRequest.getCourseId());

        if (course.isEmpty()) {
            throw new Exception("Curso não encontrado");
        }


        if (!course.get().getInstructorId().equals(instructorId)) {
            throw new ForbiddenException("Não permitido");
        }

        var orderExists = this.moduleRepository.findByCourseIdAndOrder(createModuleRequest.getCourseId(),
                createModuleRequest.getOrder());

        if (orderExists.isPresent()) {
            throw new Exception("Ordem já cadastrada para um outro modulo");
        }

        var titleExisits = this.moduleRepository.findByCourseIdAndTitle(createModuleRequest.getCourseId(), createModuleRequest.getTitle());

        if (titleExisits.isPresent()) {
            throw new Exception("Titulo já cadastrado");
        }

        var moduleEntity = ModuleEntity.builder()
                .courseId(createModuleRequest.getCourseId())
                .title(createModuleRequest.getTitle())
                .description(createModuleRequest.getDescription())
                .order(createModuleRequest.getOrder())
                .build();

        moduleEntity = this.moduleRepository.save(moduleEntity);

        return moduleEntity.getId();
    }
}
