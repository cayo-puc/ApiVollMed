package med.voll.api.DTO;

import jakarta.validation.constraints.NotNull;

public record AtualizarMedicoDTO(
    @NotNull //nao é not blank porque nao é uma string
    Long id,
    String nome,
    String telefone, 
    EnderecoDTO endereco
    ) {
    
}
