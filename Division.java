import javax.swing.JOptionPane;

public class Division {

    public double ejecutarDivision(double a, double b) {

        if (b == 0) {
            JOptionPane.showMessageDialog(null,
                    "No se puede dividir entre cero.");
            return 0;
        }

        return a / b;
    }
}
