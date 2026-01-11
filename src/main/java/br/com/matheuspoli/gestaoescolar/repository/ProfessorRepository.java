package br.com.matheuspoli.gestaoescolar.repository;
import br.com.matheuspoli.gestaoescolar.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {}
