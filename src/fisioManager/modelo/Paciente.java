package fisioManager.modelo;

import fisioManager.*;

public class Paciente {
    
    private int id;
    private String nome;
    private String cpf;
    private String endereco;
    private String cidade;
    private String telefone;
    private java.time.LocalDate dataNascimento;
    private String observacoes;
    private String convenio;
    private int idResidencia;
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    
    public java.time.LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(java.time.LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public String getConvenio() { return convenio; }
    public void setConvenio(String convenio) { this.convenio = convenio; }

    public int getIdResidencia() { return idResidencia; }
    public void setIdResidencia(int idResidencia) { this.idResidencia = idResidencia; }
    
}
