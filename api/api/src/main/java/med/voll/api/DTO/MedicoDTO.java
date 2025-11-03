package med.voll.api.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import med.voll.api.model.EspecialidadeENUM;

public record MedicoDTO(
    @NotBlank //bin, indica que um atributo do tipo String não pode ser nulo e nem vazio
    String nome,

    @NotBlank 
    @Email //bin, validaçao para email
    String email,

    @NotBlank
    String telefone,

    @NotBlank
    @Pattern(regexp = "\\d{4,6}")//bin, diz que são digitos e que tem tamanho de 4 a 6
    String crm,

    @NotNull//bin, nao é not blank pois nao é string
    EspecialidadeENUM especialidade,

    @NotNull
    @Valid//bin, avisa que vai ter outras validaçoes do bin dentro do dto
    EnderecoDTO endereco 
    ) {
}
