package br.com.gustavohenrique.gestao_cursos.auth.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder
public class CreateAthResponse {

    private String acess_token;
    private Date created_at;
    private Date exprires_in;
}
