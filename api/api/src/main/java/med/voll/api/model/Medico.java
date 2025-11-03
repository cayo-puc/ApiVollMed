package med.voll.api.model;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.voll.api.DTO.AtualizarMedicoDTO;
import med.voll.api.DTO.MedicoDTO;


@Table(name="medicos") //jpa, os dados vao ficar numa table medico
@Entity(name="Medico") //jpa, avisa que medico é uma entidade
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id") //Lombok, gera automaticamente os métodos equals() e hashCode() com base apenas no campo indicado ("id")
public class Medico {

    @Id 
    @GeneratedValue(strategy= GenerationType.IDENTITY) //jpa, o campo será gerado automaticamente pelo banco de dados, geralmente como auto incremento
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String crm;

    @Enumerated(EnumType.STRING) //jpa, persiste um campo do tipo enum em uma tabela de banco de dados
    private EspecialidadeENUM especialidade;

    @Embedded //jpa, inclui um objeto dentro de outra entidade, como se os atributos dele fizessem parte da tabela principal no banco de dados.
    private Endereco endereco;

    private boolean ativo;

    public Medico (MedicoDTO dados){
        this.nome = dados.nome();
        this.email = dados.email();
        this.telefone = dados.telefone();
        this.crm = dados.crm();
        this.especialidade = dados.especialidade();
        this.endereco = new Endereco(dados.endereco());
        this.ativo = true;
    }

    public void atualizarInformacoes(AtualizarMedicoDTO dados){
        if(dados.nome() != null){
            this.nome = dados.nome();
        }
        if(dados.telefone() != null){
            this.telefone = dados.telefone();
        }
        if(dados.endereco() != null){
            this.endereco.atualizarInformacoes(dados.endereco());
        }
    }

    public void excluirMedico(){
        this.ativo = false;
    }
}
