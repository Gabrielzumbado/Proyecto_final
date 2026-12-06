/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_introducion_progra;

import java.util.Random;

/**
 *
 * @author gabrielzumbadoortiz
 */
public class EventoAuditorio {
    
    //Atributos par el Auditorio
    private int idEvento;
    private String nombreEvento;
    private String responsable;
    private String fecha;
    private int horaInicio;
    private int horaFin;
    private int cantidadPersonas;
    
    //constructor

    public EventoAuditorio() {
        Random aleatorio = new Random();
        this.idEvento = aleatorio.nextInt(1000,9999);
    }
    // constructo de paramentros 

    public EventoAuditorio(String nombreEvento, String responsable, String fecha, int horaInicio, int horaFin, int cantidadPersonas) {
        Random aleatorio = new Random();
        this.idEvento = aleatorio.nextInt(1000,9999);
        this.nombreEvento = nombreEvento;
        this.responsable = responsable;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.cantidadPersonas = cantidadPersonas;
    }
    //getters y setters

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public String getNombreEvento() {
        return nombreEvento;
    }

    public void setNombreEvento(String nombreEvento) {
        this.nombreEvento = nombreEvento;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(int horaInicio) {
        this.horaInicio = horaInicio;
    }

    public int getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(int horaFin) {
        this.horaFin = horaFin;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }
    //metodo para la hora 
    public String obtenerRangoHorario(){
        return this.horaInicio + ":00 AM a " + this.horaFin + ":00 PM ";
    }    
}
