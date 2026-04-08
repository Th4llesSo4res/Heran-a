public class ContaJuridica extends Conta {
    private PessoaJuridica titular;

    public ContaJuridica(String numeroConta, String banco, String agencia, double saldo, PessoaJuridica titular) {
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
    public boolean transferir(ContaJuridica ContaDestino, double valor)
    {
        if (this.sacar(valor)) {
            ContaDestino.depositar(valor);
            return true;
        }
        return false;
    }

    
}
