import javax.swing.JOptionPane;
import clases.ModeloDatos;
import clases.Paciente;
import clasesEmpleado.EmpleadoEventual;
import clasesEmpleado.EmpleadoPlanilla;
import clasesEmpleado.Medico;

public class Procesos {
    private ModeloDatos miModeloDatos;

    public Procesos() {
        miModeloDatos = new ModeloDatos();
        presentarMenuOpciones();
    }

    private void presentarMenuOpciones() {
        String[] opciones = {
            "1. Registrar Paciente",
            "2. Registrar Empleado",
            "3. Registrar Cita Médica",
            "4. Imprimir Información",
            "5. Salir"
        };

        while (true) {
            int opcion = JOptionPane.showOptionDialog(
                null,
                "MENU HOSPITAL\n\nSeleccione una opción:",
                "Hospital - Menú Principal",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                opciones,
                opciones[0]
            );

            if (opcion == JOptionPane.CLOSED_OPTION || opcion == 4) {
                System.out.println("El sistema ha terminado!");
                break;
            }

            switch (opcion) {
                case 0 -> registrarPaciente();
                case 1 -> registrarEmpleado();
                case 2 -> registrarCitaMedica();
                case 3 -> imprimirInformacion();
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void registrarPaciente() {
        System.out.println("Iniciando registro de paciente...");
        Paciente miPaciente = new Paciente();
        miPaciente.registrarDatos();
        miModeloDatos.registrarPersona(miPaciente);
    }

    private void registrarEmpleado() {
        String[] tipos = { "1. Empleado Eventual", "2. Empleado Planilla" };
        int tipoEmpleado = JOptionPane.showOptionDialog(
            null,
            "Registro de empleado\n\nSeleccione el tipo:",
            "Registrar Empleado",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            tipos,
            tipos[0]
        );
        if (tipoEmpleado == JOptionPane.CLOSED_OPTION) return;

        switch (tipoEmpleado) {
            case 0 -> {
                EmpleadoEventual miEmpleadoEventual = new EmpleadoEventual();
                miEmpleadoEventual.registrarDatos();
                miModeloDatos.registrarPersona(miEmpleadoEventual);
            }
            case 1 -> {
                int esMedico = JOptionPane.showConfirmDialog(
                    null,
                    "¿Este empleado es médico?",
                    "Tipo específico",
                    JOptionPane.YES_NO_CANCEL_OPTION
                );
                if (esMedico == JOptionPane.CANCEL_OPTION || esMedico == JOptionPane.CLOSED_OPTION) return;

                if (esMedico == JOptionPane.YES_OPTION) {
                    Medico miMedico = new Medico();
                    miMedico.registrarDatos();
                    miModeloDatos.registrarPersona(miMedico);
                } else {
                    EmpleadoPlanilla miEmpleadoPlanilla = new EmpleadoPlanilla();
                    miEmpleadoPlanilla.registrarDatos();
                    miModeloDatos.registrarPersona(miEmpleadoPlanilla);
                }
            }
            default -> System.out.println("Tipo de empleado inválido.");
        }
    }

    private void imprimirInformacion() {
        String[] opciones = {
            "1. Listar Pacientes",
            "2. Listar Empleados Eventuales",
            "3. Listar Empleados por Planilla (y Médicos)",
            "4. Listar Médicos"
        };

        int opcion = JOptionPane.showOptionDialog(
            null,
            "MENU IMPRESIONES\n\nSeleccione una opción:",
            "Imprimir Información",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            opciones,
            opciones[0]
        );
        if (opcion == JOptionPane.CLOSED_OPTION) return;

        System.out.println("******************************************");
        switch (opcion) {
            case 0 -> miModeloDatos.imprimirPacientes();
            case 1 -> miModeloDatos.imprimirEmpleadosEventuales();
            case 2 -> miModeloDatos.imprimirEmpleadosPorPlanilla(); // incluye médicos (punto 2)
            case 3 -> miModeloDatos.imprimirMedicos();
            default -> System.out.println("No existe esa opción");
        }
    }

    private void registrarCitaMedica() {
        JOptionPane.showMessageDialog(null, "Módulo de citas en construcción.");
    }
}
