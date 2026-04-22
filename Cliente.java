

public class Cliente {
    
    private int noCuenta;
    private String nombreCliente;
    private float saldo;
    private float limiteCredito;

    public Cliente(int NoCuenta, String nombreCliente,float limiteCredito,float saldo){
        this.saldo = saldo;
        this.noCuenta = NoCuenta;
        this.nombreCliente = nombreCliente;
        this.limiteCredito = limiteCredito;
    }

    public int getNoCuenta() {
        return noCuenta;
    }

    public void setNoCuenta(int noCuenta) {
        this.noCuenta = noCuenta;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public float getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(float limiteCredito) {
        this.limiteCredito = limiteCredito;
    }
    
    @Override
    public String toString() {
        return "Cliente: "+ this.nombreCliente+"\nNumero de Cuenta: "+this.noCuenta+"\nSaldo: "+this.saldo+"\nLimite de Credito:"+this.limiteCredito;
    }
    

}
