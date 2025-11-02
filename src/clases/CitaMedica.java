package clases;

import clasesEmpleado.Medico;

public class CitaMedica {

    private Paciente paciente;
    private Medico medico;
    private String servicio;
    private String fechaConsulta;
    private String horaConsulta;
    private String lugar;

    public CitaMedica(Paciente paciente, Medico medico, String servicio, String fechaConsulta, String horaConsulta, String lugar) {
        this.paciente = paciente;
        this.medico = medico;
        this.servicio = servicio;
        this.fechaConsulta = fechaConsulta;
        this.horaConsulta = horaConsulta;
        this.lugar = lugar;
    }

    public String informacionCitaMedico() {
        String datosCita = "<< INFORMACIÓN CITA MÉDICA >>\n";
        datosCita += "Paciente: " + paciente.getNombre() + "\n";
        datosCita += "Médico: " + medico.getNombre() + "\n";
        datosCita += "Motivo Consulta: " + servicio + "\n";
        datosCita += "Fecha Consulta: " + fechaConsulta + " - Hora: " + horaConsulta + "\n";
        datosCita += "Lugar: " + lugar + "\n\n";
        return datosCita;
    }
}
