import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        Calculadora calc = new Calculadora();

        int opcion;
        double resultado;

        do {

            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "CALCULADORA\n\n" +
                            "1. Sumar\n" +
                            "2. Restar\n" +
                            "3. Multiplicar\n" +
                            "4. Dividir\n" +
                            "5. Ver historial\n" +
                            "6. Salir"));

            switch (opcion) {

                case 1:

                    calc.ingresarNumeros();

                    resultado = calc.sumar();

                    JOptionPane.showMessageDialog(null,
                            "Resultado: " + resultado);

                    break;

                case 2:

                    calc.ingresarNumeros();

                    resultado = calc.restar();

                    JOptionPane.showMessageDialog(null,
                            "Resultado: " + resultado);

                    break;

                case 3:

                    calc.ingresarNumeros();

                    resultado = calc.multiplicar();

                    JOptionPane.showMessageDialog(null,
                            "Resultado: " + resultado);

                    break;

                case 4:

                    calc.ingresarNumeros();

                    resultado = calc.dividir();

                    JOptionPane.showMessageDialog(null,
                            "Resultado: " + resultado);

                    break;

                case 5:

                    JOptionPane.showMessageDialog(null,
                            calc.mostrarHistorial());

                    break;

                case 6:

                    JOptionPane.showMessageDialog(null,
                            "Programa finalizado");

                    break;

                default:

                    JOptionPane.showMessageDialog(null,
                            "Opción inválida");
            }

        } while (opcion != 6);
    }
}