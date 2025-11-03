package med.voll.api.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import med.voll.api.DTO.AtualizarMedicoDTO;
import med.voll.api.DTO.ListagemMedicoDTO;
import med.voll.api.DTO.MedicoDTO;
import med.voll.api.Repository.MedicoRepository;
import med.voll.api.model.Medico;

@RestController //spring, indica que é um controller rest
@RequestMapping("medicos")
public class MedicoController {

    @Autowired //spring, injeçao de dependencia ou seja cria e fornece automaticamente os objetos que uma classe precisa, sem precisar do new
    private MedicoRepository repository;

    @PostMapping //spring, trata requisições HTTP do tipo POST
    @Transactional //spring, gerencia transações automaticamente, garantindo que um conjunto de operações ocorra de forma atômica
    public void cadastrarMedicos(@RequestBody @Valid MedicoDTO dados ){ //@Valid avisa pro spring levar em conta as validaçoes do bin
        repository.save(new Medico(dados));
    }
    
    @GetMapping //spring, trata requisições HTTP do tipo GET
    public Page<ListagemMedicoDTO> listarMedicos(@PageableDefault(size=10, sort = {"nome"}) Pageable paginacao){ //pageable faz a paginaçao dos registros
        return repository.findAllByAtivoTrue(paginacao).map(ListagemMedicoDTO :: new); //converte uma lista de medico para lista de listagem medicos(DTO)
    }
  
    @PutMapping //spring, trata requisições HTTP do tipo PUT
    @Transactional
    public void atualizarMedico(@RequestBody @Valid AtualizarMedicoDTO dados){
        var medico = repository.getReferenceById(dados.id()); //busca um medico pelo id no banco de dados
        medico.atualizarInformacoes(dados);
    }

    @Transactional
    @DeleteMapping("/{id}") //spring, trata requisições HTTP do tipo DELETE
    public void excluirMedico(@PathVariable Long id){ //especifica que o parametro vem da url
        var medico = repository.getReferenceById(id);
        medico.excluirMedico();
    }
}
