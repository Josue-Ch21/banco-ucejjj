public class Cliente {

    public Cliente() {

    }
    public int length;
    private int id;
    private String nombre;
    private String apellido;
    private String cedula;

    private Cuenta[] cuentas;
    private int numCuentas;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public int getNumCuentas() {
        return numCuentas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public Cliente (int id, String nombre, String apellido, String cedula){

        this. id=id;
        this.nombre= nombre;
        this.apellido= apellido;
        this.cedula= cedula;

        cuentas = new Cuenta[2];
        numCuentas=0;
    }

    public void nuevaCuenta(double saldoInicial){

        if (numCuentas== cuentas.length){
            Cuenta[] nuevo = new Cuenta[cuentas.length*2];

            for (int i= 0; i<cuentas.length; i++){
                nuevo[i]= cuentas[i];
            }
            cuentas = nuevo;
        }
        cuentas[numCuentas]= new Cuenta(saldoInicial);
        numCuentas++;
    }

    public Cuenta[] consultarCuentas() {
        return cuentas;
    }
    public  boolean editarCuenta(int pos, double nuevoSaldo){
        if (pos>= 0 && pos < numCuentas){
            cuentas[pos].setSaldo(nuevoSaldo);
            return true;
        }
        return false;
    }
    public boolean eliminarCuenta(int pos){
        if (pos >=0 && pos <numCuentas){
            for (int i=pos; i<numCuentas-1;i++){
                cuentas[i]= cuentas[i+1];

            }
            cuentas[numCuentas-1]=null;
            numCuentas--;

            return true;
        }
        return false;
    }
    public Cuenta buscarCuenta(int pos){
        if (pos>=0 && pos <numCuentas){
            return cuentas[pos];

        }
        return null;
    }
    @Override
    public String toString(){

        return "ID:"+id+
                "Nombre:"+nombre+
                "Apellido"+apellido+
                "Cedula:"+cedula;
    }
}
