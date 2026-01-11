package br.com.matheuspoli.gestaoescolar.service;

import br.com.matheuspoli.gestaoescolar.model.Aluno;
import br.com.matheuspoli.gestaoescolar.model.Professor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ViaCepService {

    // Método para completar endereço de ALUNO
    public void completarEndereco(Aluno aluno) {
        if (aluno.getCep() == null || aluno.getCep().isEmpty()) {
            return;
        }

        String url = "https://viacep.com.br/ws/" + aluno.getCep() + "/json/";
        RestTemplate restTemplate = new RestTemplate();

        try {
            ViaCepResponse resposta = restTemplate.getForObject(url, ViaCepResponse.class);
            if (resposta != null && resposta.getCep() != null) {
                aluno.setLogradouro(resposta.getLogradouro());
                aluno.setBairro(resposta.getBairro());
                aluno.setCidade(resposta.getLocalidade());
                aluno.setEstado(resposta.getUf());
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar CEP (Aluno): " + e.getMessage());
        }
    }

    // Método para completar endereço de PROFESSOR
    public void completarEndereco(Professor professor) {
        if (professor.getCep() == null || professor.getCep().isEmpty()) {
            return;
        }

        String url = "https://viacep.com.br/ws/" + professor.getCep() + "/json/";
        RestTemplate restTemplate = new RestTemplate();

        try {
            ViaCepResponse resposta = restTemplate.getForObject(url, ViaCepResponse.class);
            if (resposta != null && resposta.getCep() != null) {
                professor.setLogradouro(resposta.getLogradouro());
                professor.setBairro(resposta.getBairro());
                professor.setCidade(resposta.getLocalidade());
                professor.setEstado(resposta.getUf());
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar CEP (Professor): " + e.getMessage());
        }
    }
}


class ViaCepResponse {
    private String cep;
    private String logradouro;
    private String bairro;
    private String localidade; 
    private String uf;

    // Getters e Setters
    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }
    public String getLogradouro() { return logradouro; }
    public void setLogradouro(String logradouro) { this.logradouro = logradouro; }
    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }
    public String getLocalidade() { return localidade; }
    public void setLocalidade(String localidade) { this.localidade = localidade; }
    public String getUf() { return uf; }
    public void setUf(String uf) { this.uf = uf; }
}