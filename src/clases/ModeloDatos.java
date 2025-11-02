package clases;

import clasesEmpleado.EmpleadoPlanilla;
import clasesEmpleado.EmpleadoEventual;
import clasesEmpleado.Medico;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ModeloDatos {
    private HashMap<String, Paciente> pacientesMap = new HashMap<>();
    private HashMap<String, EmpleadoPlanilla> empleadosPlanillaMap = new HashMap<>();
    private HashMap<String, EmpleadoEventual> empleadosEventualMap = new HashMap<>();
    private HashMap<String, Medico> medicosMap = new HashMap<>();
    private ArrayList<CitaMedica> citasList = new ArrayList<>();

    // ----- REGISTROS con control de duplicados (punto 3)
    public void registrarPersona(Paciente miPaciente) {
        String doc = miPaciente.getNumeroDeDNI();
        if (doc == null || doc.isEmpty()) { System.out.println("Documento inválido. No se registró el paciente."); return; }
        if (pacientesMap.containsKey(doc)) { System.out.println("Paciente duplicado. No se registró."); return; }
        pacientesMap.put(doc, miPaciente);
        System.out.println("Se ha registrado el paciente " + miPaciente.getNombre() + " satisfactoriamente");
    }

    public void registrarPersona(EmpleadoPlanilla miEmpPlanilla) {
        String doc = miEmpPlanilla.getNumeroDeDNI();
        if (doc == null || doc.isEmpty()) { System.out.println("Documento inválido. No se registró el empleado por planilla."); return; }
        if (empleadosPlanillaMap.containsKey(doc)) { System.out.println("Empleado por planilla duplicado. No se registró."); return; }
        empleadosPlanillaMap.put(doc, miEmpPlanilla);
        System.out.println("Se ha registrado el empleado por planilla " + miEmpPlanilla.getNombre() + " satisfactoriamente");
    }

    public void registrarPersona(EmpleadoEventual miEmpEventual) {
        String doc = miEmpEventual.getNumeroDeDNI();
        if (doc == null || doc.isEmpty()) { System.out.println("Documento inválido. No se registró el empleado eventual."); return; }
        if (empleadosEventualMap.containsKey(doc)) { System.out.println("Empleado eventual duplicado. No se registró."); return; }
        empleadosEventualMap.put(doc, miEmpEventual);
        System.out.println("Se ha registrado el empleado eventual " + miEmpEventual.getNombre() + " satisfactoriamente");
    }

    public void registrarPersona(Medico miMedico) {
        String doc = miMedico.getNumeroDeDNI();
        if (doc == null || doc.isEmpty()) { System.out.println("Documento inválido. No se registró el médico."); return; }
        if (medicosMap.containsKey(doc)) { System.out.println("Médico duplicado. No se registró."); return; }
        medicosMap.put(doc, miMedico);
        System.out.println("Se ha registrado el médico " + miMedico.getNombre() + " satisfactoriamente");
    }

    public void registrarCitaMedica(CitaMedica miCita) {
        citasList.add(miCita);
        System.out.println("Se ha registrado la cita exitosamente\n");
        System.out.println(miCita.informacionCitaMedico());
    }

    // ----- CONSULTAS individuales (punto 5)
    public Paciente consultarPacientePorDocumento(String doc) { return pacientesMap.get(doc); }
    public EmpleadoEventual consultarEmpleadoEventualPorDocumento(String doc) { return empleadosEventualMap.get(doc); }
    public EmpleadoPlanilla consultarEmpleadoPlanillaPorDocumento(String doc) { return empleadosPlanillaMap.get(doc); }
    public Medico consultarMedicoPorDocumento(String doc) { return medicosMap.get(doc); }

    // ----- IMPRESIONES con “no hay datos” (punto 1) y punto 2 en planilla
    public void imprimirPacientes() {
        if (pacientesMap.isEmpty()) { System.out.println("No hay pacientes registrados."); return; }
        String msj = "PACIENTES REGISTRADOS\n";
        for (Paciente p : pacientesMap.values()) p.imprimirDatosPersona(msj);
    }

    public void imprimirEmpleadosEventuales() {
        if (empleadosEventualMap.isEmpty()) { System.out.println("No hay empleados eventuales registrados."); return; }
        String msj = "EMPLEADOS EVENTUALES REGISTRADOS\n";
        for (EmpleadoEventual e : empleadosEventualMap.values()) e.imprimirDatosPersona(msj);
    }

    // PUNTO 2: Al consultar planilla, también mostrar médicos con diferenciación
    public void imprimirEmpleadosPorPlanilla() {
        if (empleadosPlanillaMap.isEmpty()) {
            System.out.println("No hay empleados por planilla registrados.");
        } else {
            String msj = "EMPLEADOS POR PLANILLA REGISTRADOS\n";
            for (EmpleadoPlanilla ep : empleadosPlanillaMap.values()) ep.imprimirDatosPersona(msj);
        }

        if (medicosMap.isEmpty()) {
            System.out.println("(No hay médicos registrados para mostrar junto con planilla).");
        } else {
            System.out.println("--- MÉDICOS REGISTRADOS (mostrados junto con planilla) ---");
            String msjMed = "MÉDICO\n";
            for (Map.Entry<String, Medico> elemento : medicosMap.entrySet()) {
                elemento.getValue().imprimirDatosPersona(msjMed);
            }
        }
    }

    public void imprimirMedicos() {
        if (medicosMap.isEmpty()) { System.out.println("No hay médicos registrados."); return; }
        String msj = "MEDICOS REGISTRADOS\n";
        for (Medico m : medicosMap.values()) m.imprimirDatosPersona(msj);
    }

    public void imprimirCitasMedicasProgramadas() {
        System.out.println("CITAS MÉDICAS PROGRAMADAS\n");
        if (citasList.isEmpty()) {
            System.out.println("No existen citas programadas");
            return;
        }
        for (CitaMedica c : citasList) System.out.println(c.informacionCitaMedico());
    }
}
