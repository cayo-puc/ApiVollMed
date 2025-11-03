package med.voll.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.DTO.AtualizarPacienteDTO;
import med.voll.api.DTO.ListagemPacienteDTO;
import med.voll.api.DTO.PacienteDTO;
import med.voll.api.Repository.PacientesRepository;
import med.voll.api.model.Paciente;


@RestController
@RequestMapping("pacientes")
public class PacienteController {

    @Autowired
    private PacientesRepository repository;

    @PostMapping
    @Transactional
    public void cadastrarPacientes(@RequestBody @Valid PacienteDTO dados ){
        repository.save(new Paciente(dados));
    }

    @GetMapping
    public Page<ListagemPacienteDTO> listarPacientes(@PageableDefault(size=10, sort = {"nome"}) Pageable paginacao){
        return repository.findAllByAtivoTrue(paginacao).map(ListagemPacienteDTO :: new);
    }

    @Transactional
    @PutMapping
    public void atualizarPaciente(@RequestBody @Valid AtualizarPacienteDTO dados){
        var paciente = repository.getReferenceById(dados.id());
        paciente.atualizarInformacoes(dados);
    }

    @Transactional
    @DeleteMapping("/{id}")
    public void excluirPaciente(@PathVariable Long id){
        var paciente = repository.getReferenceById(id);
        paciente.excluirPaciente();
    }
}
