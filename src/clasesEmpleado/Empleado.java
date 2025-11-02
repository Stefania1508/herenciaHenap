package clasesEmpleado;

import clases.Persona;           // IMPORTANTE para heredar getters de Persona
import javax.swing.JOptionPane;

public class Empleado extends Persona {

    private String codigoDeEmpleado;
    private int numeroDeHorasExtras;
    private String fechaDeIngreso;
    private String area;
    private String cargo;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        codigoDeEmpleado = JOptionPane.showInputDialog("Ingrese el código de empleado");
        try {
            numeroDeHorasExtras = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de horas extras"));
        } catch (NumberFormatException e) {
            numeroDeHorasExtras = 0;
        }
        fechaDeIngreso = JOptionPane.showInputDialog("Ingrese la fecha de ingreso (dd/mm/aa)");
        area = JOptionPane.showInputDialog("Ingrese el área");
        cargo = JOptionPane.showInputDialog("Ingrese el cargo");
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        datos += "Código de Empleado: " + codigoDeEmpleado + "\n";
        datos += "Número de Horas Extras: " + numeroDeHorasExtras + "\n";
        datos += "Fecha de Ingreso: " + fechaDeIngreso + "\n";
        datos += "Área: " + area + "\n";
        datos += "Cargo: " + cargo + "\n";
        System.out.println(datos);
    }
}
