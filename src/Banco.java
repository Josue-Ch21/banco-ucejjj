public class Banco {
    public Banco() {

    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumClientes() {
        return numClientes;
    }
    private String nombre;

    private Cliente[] clientes;
    private int numClientes;

    public Banco(String nombre){
        this.nombre=nombre;
        clientes = new Cliente[2];
        numClientes= 0;
    }

    //nuevo cliente
    public void nuevoCliente(Cliente cliente){
        if (numClientes== clientes.length){
            Cliente[]nuevo = new Cliente[clientes.length*2];
            for (int i=0; i < clientes.length; i++){

                nuevo[i]=clientes[i];

            }
            clientes= nuevo;

        }
        clientes[numClientes]= cliente;
        numClientes++;
    }

    //consultar cliente
    public Cliente[]consultarClientes(){
        return clientes;
    }
    public boolean editarClientes(int pos, Cliente cliente){
        if (pos>=0 && pos< numClientes){
            clientes[pos]= cliente;
            return true;
        }
        return false;
    }

    //eliminar cliente
    public boolean eliminarCliente(int pos){
        if (pos >= 0 && pos < numClientes){

            for (int i = pos; i < numClientes - 1; i++){
                clientes[i]= clientes[i + 1];

            }
            clientes[numClientes - 1] = null;
            numClientes--;

            return true;
        }
        return false;
    }
    //buscar cliente
    public Cliente buscarCliente(int pos){
        if (pos >= 0 && pos < numClientes){
            return clientes[pos];
        }
        return null;
    }

}
