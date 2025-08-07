package br.com.gustavohenrique.gestao_cursos.auth.dto;

import lombok.Data;

@Data
public class CreateAuthRequest {

    private String password;
    private String email;
}
