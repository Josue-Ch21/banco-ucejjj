public class Cuenta {

    private double saldo;




    public Cuenta(){
        saldo = 0;
    }

    public Cuenta(double saldoInicial){
        saldo = saldoInicial;
    }

    //Getter
    public double getSaldo(){
        return saldo;
    }

    //Setter

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }


    public boolean depositar(double monto){
        if (monto>0) {
            saldo = saldo + monto;
            return true;
        }
        return false;
    }

    public boolean retirar (double monto) {

        if (monto > 0 && monto <= saldo) {
            saldo = saldo - monto;
            return true;
        }
        return false;
    }
    @Override
    public String toString(){
        return "Saldo:$"+ saldo;
    }

}
