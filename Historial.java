import java.util.ArrayList;

public class Historial {

    private ArrayList<String> operaciones;

    public Historial() {
        operaciones = new ArrayList<>();
    }

    public void agregar(double a, double b, double resultado, String operacion) {
        operaciones.add(a + " " + operacion + " " + b + " = " + resultado);
    }

    public String obtenerTodo() {

        if (operaciones.isEmpty()) {
            return "No hay operaciones.";
        }

        String historial = "";

        for (String op : operaciones) {
            historial += op + "\n";
        }

        return historial;
    }

    public void limpiar() {
        operaciones.clear();
    }

    public String obtenerUltimo() {

        if (operaciones.isEmpty()) {
            return "No hay operaciones.";
        }

        return operaciones.get(operaciones.size() - 1);
    }
}
