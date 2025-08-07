package br.com.gustavohenrique.gestao_cursos.modules.courses.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateModuleRequest {

    @NotBlank
    @Length(min = 1, max = 200)
    private String title;

    @NotBlank
    @Length(min = 1, max = 300)
    private String description;

    @NotNull
    private Integer order;

    @NotNull
    private UUID courseId;
}
