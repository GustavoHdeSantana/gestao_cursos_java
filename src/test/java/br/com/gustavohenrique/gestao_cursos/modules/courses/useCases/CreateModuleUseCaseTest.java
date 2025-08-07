package br.com.gustavohenrique.gestao_cursos.modules.courses.useCases;

import br.com.gustavohenrique.gestao_cursos.exceptions.ForbiddenException;
import br.com.gustavohenrique.gestao_cursos.modules.courses.dto.CreateModuleRequest;
import br.com.gustavohenrique.gestao_cursos.modules.courses.entities.CourseEntity;
import br.com.gustavohenrique.gestao_cursos.modules.courses.entities.ModuleEntity;
import br.com.gustavohenrique.gestao_cursos.modules.courses.repositories.CourseRepository;
import br.com.gustavohenrique.gestao_cursos.modules.courses.repositories.ModuleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class CreateModuleUseCaseTest {

    @InjectMocks
    CreateModuleUseCase createModuleUseCase;

    @Mock
    CourseRepository courseRepository;

    @Mock
    ModuleRepository moduleRepository;

    @Test
    public void should_be_able_to_create_module() {

        UUID courseId = UUID.randomUUID();
        UUID instructorId = UUID.randomUUID();

        var createModuleRequest = CreateModuleRequest.builder().title("title_test").description("description_test").order(1).courseId(courseId).build();

        CourseEntity courseEntity = new CourseEntity();
        courseEntity.setId(courseId);
        courseEntity.setInstructorId(instructorId);

        var moduleEntity = ModuleEntity.builder().id(UUID.randomUUID()).build();

        when(courseRepository.findById(courseId)).thenReturn(Optional.of(courseEntity));
        when(moduleRepository.findByCourseIdAndOrder(courseId, createModuleRequest.getOrder())).thenReturn(Optional.empty());
        when(moduleRepository.findByCourseIdAndTitle(courseId, createModuleRequest.getTitle())).thenReturn(Optional.empty());
        when(moduleRepository.save(any())).thenReturn(moduleEntity);

        try {
           var id=  this.createModuleUseCase.execute(createModuleRequest, instructorId);
           assertNotNull(id);
        } catch (Exception e) {
            fail(e.getMessage());
        }

    }


    @Test
    public void should_not_be_able_to_create_a_module_if_course_does_not_exist() {
        UUID courseId = UUID.randomUUID();
        UUID instructorId = UUID.randomUUID();
        when(courseRepository.findById(courseId)).thenReturn(Optional.empty());

        var createModuleRequest = CreateModuleRequest.builder().courseId(courseId).build();

        Exception exception = assertThrows(Exception.class, () -> {
            this.createModuleUseCase.execute(createModuleRequest, instructorId);
        });

        assertEquals(exception.getMessage(), "Curso não encontrado");
    }


    @Test
    public void should_not_be_able_to_create_a_module_if_instructor_is_incorrect() {
        UUID courseId = UUID.randomUUID();
        UUID instructorId = UUID.randomUUID();

        CourseEntity courseEntity = new CourseEntity();
        courseEntity.setId(courseId);
        courseEntity.setInstructorId(UUID.randomUUID());

        when(courseRepository.findById(courseId)).thenReturn(Optional.of(courseEntity));

        var createModuleRequest = CreateModuleRequest.builder().courseId(courseId).build();

        assertThrows(ForbiddenException.class, () -> {
            this.createModuleUseCase.execute(createModuleRequest, instructorId);
        });

    }

}
