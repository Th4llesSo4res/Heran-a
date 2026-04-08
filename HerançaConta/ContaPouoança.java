public class ContaPouoança extends ContaCorrente {

    public ContaPouoança(String numeroConta, String banco, String agencia, double saldo, PessoaFisica titular) {
        super(numeroConta, banco, agencia, saldo, titular);
    }

    public void rendimento(){
        super.setSaldo(super.getSaldo() * 1.005);
    }
    
}
