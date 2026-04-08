class Pessoa{
    private String nome;
    private String telefone;
    private String Cpf;
    private String endereço;
    public Pessoa(String nome, String telefone, String cpf, String endereço) {
        this.nome = nome;
        this.telefone = telefone;
        Cpf = cpf;
        this.endereço = endereço;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    public String getCpf() {
        return Cpf;
    }
    public void setCpf(String cpf) {
        Cpf = cpf;
    }
    public String getEndereço() {
        return endereço;
    }
    public void setEndereço(String endereço) {
        this.endereço = endereço;
    }

    
}