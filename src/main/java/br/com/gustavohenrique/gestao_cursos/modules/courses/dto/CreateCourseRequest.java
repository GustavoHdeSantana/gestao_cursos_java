package br.com.gustavohenrique.gestao_cursos.modules.courses.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class CreateCourseRequest {

    private String title;
    private String description;
}
