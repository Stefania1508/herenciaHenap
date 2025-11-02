package clases;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Paciente extends Persona {

    private int numeroHistoriaClinica; // sin tilde para evitar problemas de encoding
    private String sexo;
    private String grupoSanguineo;
    private ArrayList<String> listaMedicamentosAlergico;

    // Encapsulación con try/catch (punto 4)
    public void setNumeroHistoriaClinicaDesdeTexto(String texto) {
        try {
            int n = Integer.parseInt(texto.trim());
            if (n <= 0) throw new NumberFormatException("Debe ser positivo");
            this.numeroHistoriaClinica = n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Historia clínica inválida. Debe ser un entero positivo.");
        }
    }

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        listaMedicamentosAlergico = new ArrayList<>();

        while (true) {
            String t = JOptionPane.showInputDialog("Ingrese el número de la historia clínica");
            if (t == null) { numeroHistoriaClinica = 0; break; }
            try {
                setNumeroHistoriaClinicaDesdeTexto(t);
                break;
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }

        sexo = JOptionPane.showInputDialog("Ingrese el sexo");
        grupoSanguineo = JOptionPane.showInputDialog("Ingrese el grupo sanguíneo");

        String pregunta = JOptionPane.showInputDialog("¿Es alérgico a algún medicamento? (si/no)");
        if (pregunta != null && pregunta.equalsIgnoreCase("si")) {
            String continuar;
            do {
                String medicamento = JOptionPane.showInputDialog("Ingrese el nombre del medicamento");
                if (medicamento != null && !medicamento.trim().isEmpty()) {
                    listaMedicamentosAlergico.add(medicamento.trim());
                }
                continuar = JOptionPane.showInputDialog("¿Agregar otro? (si/no)");
            } while (continuar != null && continuar.equalsIgnoreCase("si"));
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        datos += "Número Historia Clínica: " + numeroHistoriaClinica + "\n";
        datos += "Sexo: " + sexo + "\n";
        datos += "Grupo Sanguíneo: " + grupoSanguineo + "\n";
        if (listaMedicamentosAlergico.size() > 0) {
            datos += "Medicamentos alérgicos:\n";
            for (String med : listaMedicamentosAlergico) {
                datos += "\t- " + med + "\n";
            }
        } else {
            datos += "No presenta alergias.\n";
        }
        System.out.println(datos);
    }
}
