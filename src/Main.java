import java.util.Scanner;
import Validaciones.Validaciones;

public class Main {

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    // Crear banco
    System.out.print("Ingrese nombre del banco: ");
    String nombreBanco = sc.nextLine();

    Banco banco = new Banco(nombreBanco);

    // =========================
    // DATOS DEL CLIENTE
    // =========================

    System.out.print("Ingrese ID del cliente: ");
    int id = sc.nextInt();
    sc.nextLine(); // limpiar buffer

    // VALIDACIONES
    String nombre = Validaciones.ingresarNombre();
    String apellido = Validaciones.ingresarNombre();
    String cedula = Validaciones.ingresarCedula();

    // Crear cliente
    Cliente c1 = new Cliente(id, nombre, apellido, cedula);

    // =========================
    // CREAR CUENTAS
    // =========================

    System.out.println("\nSaldo cuenta 1");
    double saldo1 = Validaciones.ingresarMonto();
    c1.nuevaCuenta(saldo1);

    System.out.println("\nSaldo cuenta 2");
    double saldo2 = Validaciones.ingresarMonto();
    c1.nuevaCuenta(saldo2);

    // Agregar cliente al banco
    banco.nuevoCliente(c1);

    // =========================
    // MOSTRAR CLIENTE
    // =========================

    Cliente buscando = banco.buscarCliente(0);

    System.out.println("\n=== CLIENTE ===");
    System.out.println(buscando);

    // =========================
    // MOSTRAR CUENTA
    // =========================

    Cuenta cuenta = buscando.buscarCuenta(0);

    System.out.println("\n=== CUENTA ===");
    System.out.println(cuenta);

    // =========================
    // DEPOSITAR
    // =========================

    System.out.println("\nIngrese valor a depositar:");
    double deposito = Validaciones.ingresarMonto();

    cuenta.depositar(deposito);

    System.out.println("Cuenta después del depósito:");
    System.out.println(cuenta);

    // =========================
    // RETIRAR
    // =========================

    double retiro = Validaciones.retirarMonto(cuenta.getSaldo());

    cuenta.retirar(retiro);

    System.out.println("Cuenta después del retiro:");
    System.out.println(cuenta);

    sc.close();
  }
}