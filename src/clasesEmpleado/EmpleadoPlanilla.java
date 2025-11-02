package clasesEmpleado;

import javax.swing.JOptionPane;

public class EmpleadoPlanilla extends Empleado {

    private double salarioMensual;
    private double porcentajeAdicionalPorHoraExtra;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        try {
            salarioMensual = Double.parseDouble(JOptionPane.showInputDialog("Salario mensual"));
        } catch (NumberFormatException e) {
            salarioMensual = 0;
        }
        try {
            porcentajeAdicionalPorHoraExtra = Double.parseDouble(
                JOptionPane.showInputDialog("Porcentaje adicional por hora extra")
            );
        } catch (NumberFormatException e) {
            porcentajeAdicionalPorHoraExtra = 0;
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        datos += "Salario Mensual: " + salarioMensual + "\n";
        datos += "Porcentaje Adicional Por Hora Extra: " + porcentajeAdicionalPorHoraExtra + "\n";
        System.out.println(datos);
    }
}
