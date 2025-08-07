package br.com.gustavohenrique.gestao_cursos.modules.courses.useCases;

import br.com.gustavohenrique.gestao_cursos.exceptions.ValidationException;
import br.com.gustavohenrique.gestao_cursos.modules.courses.repositories.CourseRepository;
import br.com.gustavohenrique.gestao_cursos.modules.courses.dto.CreateCourseRequest;
import br.com.gustavohenrique.gestao_cursos.modules.courses.entities.CourseEntity;
import br.com.gustavohenrique.gestao_cursos.modules.users.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateCourseUseCase {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    public String execute(CreateCourseRequest createCourseRequest, String instructorId) throws ValidationException {
        if (!userRepository.existsById(UUID.fromString(instructorId))) {
            throw new ValidationException("Professor(a) Não Encontrado");
        }

        if(createCourseRequest.getDescription() == null && createCourseRequest.getTitle() == null) {
            throw new ValidationException("Nome e titulo obrigatórios");
        }

        CourseEntity courseEntity = CourseEntity.builder()
                .description(createCourseRequest.getDescription())
                .title(createCourseRequest.getTitle())
                .instructorId(UUID.fromString(instructorId))
                .build();

        courseEntity = this.courseRepository.save(courseEntity);

        return courseEntity.getId().toString();
    }
}
