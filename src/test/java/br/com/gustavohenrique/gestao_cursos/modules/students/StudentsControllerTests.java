package br.com.gustavohenrique.gestao_cursos.modules.students;


import br.com.gustavohenrique.gestao_cursos.modules.courses.entities.CourseEntity;
import br.com.gustavohenrique.gestao_cursos.modules.courses.repositories.CourseRepository;
import br.com.gustavohenrique.gestao_cursos.modules.users.UserRepository;
import br.com.gustavohenrique.gestao_cursos.modules.users.entities.RoleUser;
import br.com.gustavohenrique.gestao_cursos.modules.users.entities.UserEntity;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import java.util.UUID;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "aluno", roles = { "ALUNO" })
@ActiveProfiles("test")
public class StudentsControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    private UUID courseId;
    private UUID studentId;


    @BeforeEach
    void setup() {
        var student = new UserEntity();
        student.setRole(RoleUser.ALUNO);
        student.setName("Nome do Aluno");
        student.setPassword("senha123");
        student.setEmail("alunoemail"+ Math.random() + "@email.com");
        student = userRepository.save(student);
        studentId = student.getId();

        var instructor = new UserEntity();
        instructor.setRole(RoleUser.PROFESSOR);
        instructor.setName("Nome do Professor");
        instructor.setPassword("senha123");
        instructor.setEmail("professoremail"+ Math.random() +"@email.com");
        instructor = userRepository.save(instructor);

        var course = new CourseEntity();
        course.setDescription("Descrição test");
        course.setTitle("Titulo test");
        course.setInstructor(instructor);
        course.setInstructorId(instructor.getId());
        course = courseRepository.save(course);
        courseId = course.getId();
    }

    @Test
    public void should_be_able_create_a_enrollment_with_success() throws Exception {

        mockMvc.perform(
                MockMvcRequestBuilders.post("/students/enrollments/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(courseId))
                        .requestAttr("userId", studentId)
        ).andExpect(status().isOk());
    }

    @Test
    public void should_not_be_able_create_a_enrollment_if_student_is_incorrect() throws Exception {

        var studentIdIncorrect = UUID.randomUUID();

        mockMvc.perform(
                MockMvcRequestBuilders.post("/students/enrollments/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(courseId))
                        .requestAttr("userId", studentIdIncorrect)
        )
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Aluno incorreto!"));
    }

    @Test
    public void should_not_be_able_create_a_enrollment_if_course_is_incorrect() throws Exception {

        var courseIdIncorrect = UUID.randomUUID();

        mockMvc.perform(
                        MockMvcRequestBuilders.post("/students/enrollments/")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(courseIdIncorrect))
                                .requestAttr("userId", studentId)
                )
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Curso incorreto!"));
    }

    @Test
    public void should_not_be_able_create_a_enrollment_if_enrollment_already_exists() throws Exception {

        mockMvc.perform(
                MockMvcRequestBuilders.post("/students/enrollments/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(courseId))
                        .requestAttr("userId", studentId)
        ).andExpect(status().isOk());

        mockMvc.perform(
                MockMvcRequestBuilders.post("/students/enrollments/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(courseId))
                        .requestAttr("userId", studentId)
        )
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Já existe uma inscrição para este curso!"));
    }
}
