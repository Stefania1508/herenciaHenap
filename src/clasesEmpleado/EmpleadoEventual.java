package clasesEmpleado;

import javax.swing.JOptionPane;

public class EmpleadoEventual extends Empleado {

    private double honorariosPorHora;
    private String fechaTerminoContrato;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        try {
            honorariosPorHora = Double.parseDouble(JOptionPane.showInputDialog("Honorarios por hora"));
        } catch (NumberFormatException e) {
            honorariosPorHora = 0;
        }
        fechaTerminoContrato = JOptionPane.showInputDialog("Fecha término de contrato (dd/mm/aa)");
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        datos += "Honorarios por Hora: " + honorariosPorHora + "\n";
        datos += "Fecha Término del Contrato: " + fechaTerminoContrato + "\n";
        System.out.println(datos);
    }
}
