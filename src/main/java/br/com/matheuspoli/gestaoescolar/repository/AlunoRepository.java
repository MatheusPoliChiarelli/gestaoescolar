package br.com.matheuspoli.gestaoescolar.repository;

import br.com.matheuspoli.gestaoescolar.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AlunoRepository extends JpaRepository<Aluno, Long> {}