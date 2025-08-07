package br.com.gustavohenrique.gestao_cursos.modules.users.useCases;

import br.com.gustavohenrique.gestao_cursos.exceptions.ValidationException;
import br.com.gustavohenrique.gestao_cursos.modules.users.UserRepository;
import br.com.gustavohenrique.gestao_cursos.modules.users.dto.CreateUserRequest;
import br.com.gustavohenrique.gestao_cursos.modules.users.entities.UserEntity;
import br.com.gustavohenrique.gestao_cursos.utils.EmailValidator;
import br.com.gustavohenrique.gestao_cursos.utils.PasswordValidator;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class CreateUserUseCase {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String execute(CreateUserRequest user) throws ValidationException {


        if(user.getName() == null || user.getEmail() == null || user.getRole() == null || user.getPassword() == null) {
            throw new ValidationException("Preencha os campos obrigatorios");
        }

        if (!EmailValidator.isValid(user.getEmail())) {
            throw new ValidationException("Email invalido");
        }

        if (!PasswordValidator.isPasswordSecure(user.getPassword())) {
            throw new ValidationException("Senha não atende aos criterios");
        }

        Optional<UserEntity> userEntity = this.userRepository.findByEmail(user.getEmail());

        if(userEntity.isPresent()) {
            throw new RuntimeException("email já cadastrado!");
        }

        var passwordCrypt = passwordEncoder.encode(user.getPassword());

        UserEntity userToSave = UserEntity.builder()
                .email(user.getEmail())
                .password(passwordCrypt)
                .name(user.getName())
                .role(user.getRole())
                .build();

        userToSave = this.userRepository.save(userToSave);

        return "Usuario criado com sucesso " + userToSave.getId();
    }
}
