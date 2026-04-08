public abstract class Conta {
    
    private String numeroConta;
    private String banco;
    private String agencia;
    private double saldo;
    

    public Conta(String numeroConta, String banco, String agencia, double saldo) {
        this.numeroConta = numeroConta;
        this.banco = banco;
        this.agencia = agencia;
        this.saldo = saldo;
    }


    public String getNumeroConta() {
        return numeroConta;
    }


    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }


    public String getBanco() {
        return banco;
    }


    public void setBanco(String banco) {
        this.banco = banco;
    }


    public String getAgencia() {
        return agencia;
    }


    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }


    public double getSaldo() {
        return saldo;
    }


    // depositar
    public boolean depositar(double valor)
{    if (valor > 0){
        this.saldo += valor;
        return true;
    }
    return false;}


    protected void setSaldo(double d) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setSaldo'");
    }

}