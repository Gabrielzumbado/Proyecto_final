/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_introducion_progra;

/**
 *
 * @author gabrielzumbadoortiz
 */
public class Auditorio {
    //atributos
    private String nombreAuditorio;
    private int capacidadMaxima;
    private int horaApertura;
    private int horaCierre;
    private EventoAuditorio[] eventos;
    private int cantidadEventos;

    //constructor
    public Auditorio() {
        this.nombreAuditorio = "Auditorio Principal";
        this.capacidadMaxima = 100;
        this.horaApertura = 10;
        this.horaCierre = 15;
        this.eventos = new EventoAuditorio[50];
        this.cantidadEventos = 0;
    }

    //constructor parametros
    public Auditorio(String nombreAuditorio, int capacidadMaxima) {
        this.nombreAuditorio = nombreAuditorio;
        this.capacidadMaxima = capacidadMaxima;
        this.horaApertura = 10;
        this.horaCierre = 15;
        this.eventos = new EventoAuditorio[50];
        this.cantidadEventos = 0;
    }

    //getters y setters
    public String getNombreAuditorio() {
        return nombreAuditorio;
    }

    public void setNombreAuditorio(String nombreAuditorio) {
        this.nombreAuditorio = nombreAuditorio;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public int getHoraApertura() {
        return horaApertura;
    }

    public void setHoraApertura(int horaApertura) {
        this.horaApertura = horaApertura;
    }

    public int getHoraCierre() {
        return horaCierre;
    }

    public void setHoraCierre(int horaCierre) {
        this.horaCierre = horaCierre;
    }

    public EventoAuditorio[] getEventos() {
        return eventos;
    }

    public void setEventos(EventoAuditorio[] eventos) {
        this.eventos = eventos;
    }

    public int getCantidadEventos() {
        return cantidadEventos;
    }

    public void setCantidadEventos(int cantidadEventos) {
        this.cantidadEventos = cantidadEventos;
    }

    //configurar aforo
    public void configuraAuditorio(String nombre, int nuevaCapacidad) {
        this.nombreAuditorio = nombre;
        this.capacidadMaxima = nuevaCapacidad;
    }

    //validar aforo
    public boolean validarAforo(int cantidadPersonas) {
        return cantidadPersonas > 0 && cantidadPersonas <= this.capacidadMaxima;
    }

    //validar rango 10 a 15
    public boolean validarRangoHorario(int horaInicio, int horafin) {
        return horaInicio >= this.horaApertura && horafin <= this.horaCierre && horaInicio < horafin;
    }

    //evitar choques
    public boolean horarioDisponible(String fecha, int horaInicio, int horafin) {
        if (!validarRangoHorario(horaInicio, horafin)) {
            return false;
        }
        for (int i = 0; i < this.eventos.length; i++) {
            if (this.eventos[i] != null && this.eventos[i].getFecha().equalsIgnoreCase(fecha)) {
                int inicioExistente = this.eventos[i].getHoraInicio();
                int finExistente = this.eventos[i].getHoraFin();
                if (horaInicio < finExistente && horafin > inicioExistente) {
                    return false;
                }
            }
        }
        return true;
    }

    //reservacion
    public EventoAuditorio reEventoAuditorio(String nombreEvento, String responsable, String fecha, int horaInicio, int horafin, int cantidadPersonas) {
        if (!validarAforo(cantidadPersonas)) {
            return null;
        }
        if (!horarioDisponible(fecha, horaInicio, horafin)) {
            return null;
        }
        for (int i = 0; i < this.eventos.length; i++) {
            if (this.eventos[i] == null) {
                EventoAuditorio nuevo = new EventoAuditorio(nombreEvento, responsable, fecha, horaInicio, horafin, cantidadPersonas);
                this.eventos[i] = nuevo;
                this.cantidadEventos++;
                return nuevo;
            }
        }
        return null;
    }

    //cancelar evento
    public boolean cancelarEvento(int idEvento) {
        for (int i = 0; i < this.eventos.length; i++) {
            if (this.eventos[i] != null && this.eventos[i].getIdEvento() == idEvento) {
                this.eventos[i] = null;
                this.cantidadEventos--;
                return true;
            }
        }
        return false;
    }

    //reporte auditorio
    public String obtenerReporteAuditorio() {
        String reporte = "=== AGENDA DEL " + this.nombreAuditorio.toUpperCase() + " ===\n"
                + "Horario de atencion: 10:00 AM a 3:00 PM (10:00 - 15:00)\n"
                + "Aforo Maximo Permitido: " + this.capacidadMaxima + " personas\n"
                + "Total de Eventos Agendados: " + this.cantidadEventos + "\n\n";
        if (this.cantidadEventos == 0) {
            return reporte + "No hay eventos programados actualmente.";
        }
        for (int i = 0; i < this.eventos.length; i++) {
            if (this.eventos[i] != null) {
                EventoAuditorio ev = this.eventos[i];
                double porcentajeCupo = (ev.getCantidadPersonas() * 100.0) / this.capacidadMaxima;

                reporte += "ID[" + ev.getIdEvento() + "] - " + ev.getNombreEvento() + "\n"
                        + " Responsable: " + ev.getResponsable() + "\n"
                        + " Fecha y Hora: " + ev.getFecha() + " | " + ev.obtenerRangoHorario() + "\n"
                        + " Asistentes: " + ev.getCantidadPersonas() + "/" + this.capacidadMaxima
                        + " (" + String.format("%.1f", porcentajeCupo) + "% del aforo)\n\n";
            }
        }
        return reporte;
    }
}
