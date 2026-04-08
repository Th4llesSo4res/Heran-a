public class PessoaFisica extends Pessoa {
    private String cpf;
    private String rg;
    public PessoaFisica(String nome, String telefone, String cpf, String endereço, String cpf2, String rg) {
        super(nome, telefone, cpf, endereço);
        cpf = cpf2;
        this.rg = rg;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getRg() {
        return rg;
    }
    public void setRg(String rg) {
        this.rg = rg;
    }

    
    
}
