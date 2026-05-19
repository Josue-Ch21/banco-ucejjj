package Validaciones;

import java.util.Scanner;

public class Validaciones {

    static Scanner sc = new Scanner(System.in);

    // =========================
    // VALIDAR MONTO POSITIVO
    // =========================
    public static double ingresarMonto() {

        double monto;

        while (true) {
            System.out.print("Ingrese un monto positivo: ");

            if (sc.hasNextDouble()) {

                monto = sc.nextDouble();

                if (monto > 0) {
                    return monto;
                } else {
                    System.out.println("Error: el monto debe ser mayor a 0.");
                }

            } else {
                System.out.println("Error: debe ingresar números.");
                sc.next(); // limpiar dato incorrecto
            }
        }
    }

    // =========================
    // VALIDAR SALDO SUFICIENTE
    // =========================
    public static double retirarMonto(double saldo) {

        double monto;

        while (true) {

            System.out.print("Ingrese el valor a retirar: ");

            if (sc.hasNextDouble()) {

                monto = sc.nextDouble();

                if (monto <= 0) {
                    System.out.println("Error: el monto debe ser positivo.");

                } else if (monto > saldo) {
                    System.out.println("Error: saldo insuficiente.");

                } else {
                    return monto;
                }

            } else {
                System.out.println("Error: debe ingresar números.");
                sc.next();
            }
        }
    }

    // =========================
    // VALIDAR NOMBRE
    // =========================
    public static String ingresarNombre() {

        String nombre;

        while (true) {

            System.out.print("Ingrese nombre: ");
            nombre = sc.nextLine();

            if (nombre.trim().isEmpty()) {

                System.out.println("Error: el nombre no puede estar vacío.");

            } else if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {

                System.out.println("Error: el nombre solo debe contener letras.");

            } else {
                return nombre;
            }
        }
    }

    // =========================
    // VALIDAR CÉDULA
    // =========================
    public static String ingresarCedula() {

        String cedula;

        while (true) {

            System.out.print("Ingrese cédula de 10 dígitos: ");
            cedula = sc.nextLine();

            // validar solo números
            if (!cedula.matches("\\d+")) {

                System.out.println("Error: la cédula solo debe contener números.");

            } else if (cedula.length() != 10) {

                System.out.println("Error: la cédula debe tener 10 dígitos.");

            } else {
                return cedula;
            }
        }
    }

    // =========================
    // VALIDAR POSICIÓN
    // =========================
    public static int ingresarPosicion(int total) {

        int pos;

        while (true) {

            System.out.print("Ingrese posición válida: ");

            if (sc.hasNextInt()) {

                pos = sc.nextInt();

                if (pos >= 0 && pos < total) {
                    return pos;
                } else {
                    System.out.println("Error: posición fuera del rango.");
                }

            } else {

                System.out.println("Error: debe ingresar números enteros.");
                sc.next();
            }
        }
    }
}
