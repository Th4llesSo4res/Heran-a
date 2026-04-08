public class ContaEspecial extends Conta{

    private PessoaFisica titular;
    private double limite; // cheque especial


    public ContaEspecial(String numeroConta, String banco, String agencia, double saldo, PessoaFisica titular,
            double limite) {
        super(numeroConta, banco, agencia, saldo);
        this.titular = titular;
        this.limite = limite;
    }


    public PessoaFisica getTitular() {
        return titular;
    }


    public void setTitular(PessoaFisica titular) {
        this.titular = titular;
    }


    public double getLimite() {
        return limite;
    }


    public void setLimite(double limite) {
        this.limite = limite;
    }


    // sacar
    public boolean sacar(double valor)
{    if (valor > 0 && valor <= super.getSaldo() + this.limite){
        super.setSaldo(super.getSaldo() - valor);
        return true;
    }
    return false;}

    
    // transferir
    public boolean transferir(ContaEspecial ContaDestino, double valor)
    {
        if (this.sacar(valor)) {
            ContaDestino.depositar(valor);
            return true;
        }
        return false;
    }
    

    
}
