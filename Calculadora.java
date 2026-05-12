import javax.swing.JOptionPane;

public class Calculadora {

    double numeroA;
    double numeroB;

    public Historial historial;

    public Calculadora() {
        historial = new Historial();
    }

    // MÉTODOS PARA PEDIR NÚMEROS

    public void ingresarNumeros() {

        numeroA = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese el número A:"));

        numeroB = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese el número B:"));
    }


    // OPERACIONES

    public double sumar() {

        Suma suma = new Suma();

        double resultado = suma.ejecutarSuma(numeroA, numeroB);

        historial.agregar(numeroA, numeroB, resultado, "+");

        return resultado;
    }

    public double restar() {

        Resta resta = new Resta();

        double resultado = resta.ejecutarResta(numeroA, numeroB);

        historial.agregar(numeroA, numeroB, resultado, "-");

        return resultado;
    }

    public double multiplicar() {

        Multiplicacion mult = new Multiplicacion();

        double resultado = mult.ejecutarMultiplicacion(numeroA, numeroB);

        historial.agregar(numeroA, numeroB, resultado, "*");

        return resultado;
    }

    public double dividir() {

        Division div = new Division();

        double resultado = div.ejecutarDivision(numeroA, numeroB);

        historial.agregar(numeroA, numeroB, resultado, "/");

        return resultado;
    }

    public String mostrarHistorial() {
        return historial.obtenerTodo();
    }
}