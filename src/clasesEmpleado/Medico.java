package clasesEmpleado;

import javax.swing.JOptionPane;

public class Medico extends EmpleadoPlanilla {

    private String especialidad;
    private int numeroDeConsultorio;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        especialidad = JOptionPane.showInputDialog("Ingrese su especialidad");
        try {
            numeroDeConsultorio = Integer.parseInt(JOptionPane.showInputDialog("Número de consultorio"));
        } catch (NumberFormatException e) {
            numeroDeConsultorio = 0;
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        datos += "Especialidad: " + especialidad + "\n";
        datos += "Número de Consultorio: " + numeroDeConsultorio + "\n";
        System.out.println(datos);
    }
}
