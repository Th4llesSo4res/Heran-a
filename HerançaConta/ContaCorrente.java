public class ContaCorrente extends Conta {
    PessoaFisica titular;

    public ContaCorrente(String numeroConta, String banco, String agencia, double saldo, PessoaFisica titular) {
        super(numeroConta, banco, agencia, saldo);
        this.titular = titular;
    }

    // sacar
    public boolean sacar(double valor)
{    if (valor > 0 && valor <= super.getSaldo()){
        super.setSaldo(super.getSaldo() - valor);
        return true;
    }
    return false;}

    
    // transferir
    public boolean transferir(ContaCorrente ContaDestino, double valor)
    {
        if (this.sacar(valor)) {
            ContaDestino.depositar(valor);
            return true;
        }
        return false;
    }

}
