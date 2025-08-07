package br.com.gustavohenrique.gestao_cursos.auth;

import br.com.gustavohenrique.gestao_cursos.auth.dto.CreateAuthRequest;
import br.com.gustavohenrique.gestao_cursos.auth.useCases.CreateAuthUseCase;
import br.com.gustavohenrique.gestao_cursos.modules.users.entities.RoleUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private CreateAuthUseCase createAuthUseCase;

    @PostMapping("/instructor")
    public ResponseEntity<?> authInstructor(@RequestBody CreateAuthRequest createAuthRequest) {
        try {
            var token = this.createAuthUseCase.execute(createAuthRequest, RoleUser.PROFESSOR);
            return ResponseEntity.ok(token);
        } catch (Exception e) {
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    @PostMapping("/student")
    public ResponseEntity<?> authStudent(@RequestBody CreateAuthRequest createAuthRequest) {
        try {
            var token = this.createAuthUseCase.execute(createAuthRequest, RoleUser.ALUNO);
            return ResponseEntity.ok(token);
        } catch (Exception e) {
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
}
