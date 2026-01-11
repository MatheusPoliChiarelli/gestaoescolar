package br.com.matheuspoli.gestaoescolar.service;

import br.com.matheuspoli.gestaoescolar.model.Aluno;
import br.com.matheuspoli.gestaoescolar.repository.AlunoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
public class AlunoServiceTest {

    @InjectMocks
    private AlunoService service;

    @Mock 
    private AlunoRepository repository;

    @Mock
    private ViaCepService viaCepService;

    @Test
    public void deveSalvarAlunoComSucesso() {
        // Cenário (Arrange)
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Teste");
        aluno.setCpf("12345678900");
        aluno.setCep("01001000");

        // Ação (Act)
        service.salvar(aluno);

        // 3. Verificação (Assert)
        verify(viaCepService, times(1)).completarEndereco(aluno);
        verify(repository, times(1)).save(aluno);
    }
}