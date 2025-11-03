package med.voll.api.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import med.voll.api.model.Paciente;

public interface PacientesRepository extends JpaRepository<Paciente, Long> {
    Page<Paciente>findAllByAtivoTrue(Pageable paginacao);
}
