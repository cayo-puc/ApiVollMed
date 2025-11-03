package med.voll.api.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record PacienteDTO(
    @NotBlank
    String nome,

    @NotBlank
    @Email
    String email,
    
    String telefone,

    @NotBlank
    @Pattern(regexp = "\\d{11}")
    String cpf,

    @Valid
    @NotNull //nao pode usar not blank em dto
    EnderecoDTO endereco
    ){}
