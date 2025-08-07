package br.com.gustavohenrique.gestao_cursos.modules.students.entities;

import br.com.gustavohenrique.gestao_cursos.modules.courses.entities.CourseEntity;
import br.com.gustavohenrique.gestao_cursos.modules.users.entities.UserEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Table
@Entity(name = "enrollment")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "student_id")
    private UUID studentId;

    @Column(name = "course_id")
    private UUID courseId;

    @ManyToOne
    @JoinColumn(name = "student_id", updatable = false, insertable = false)
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "course_id", updatable = false, insertable = false)
    private CourseEntity course;



    @Column(name = "created_at")
    @CreationTimestamp
    private LocalDateTime created_at;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updated_at;

}
