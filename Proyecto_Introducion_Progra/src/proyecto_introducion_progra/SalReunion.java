/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_introducion_progra;

/**
 *
 * @author gabrielzumbadoortiz
 */
public class SalReunion {

    //atributos
    private String[] nombresSalas;
    private int[] capacidadesSalas;
    private String[] idEmpleadoSalas;
    private int[] personasAsignadasSalas;
    private String[][] reservasCubiculos;
    private int cantidadCubiculos;

    //constructor
    public SalReunion() {
        this.nombresSalas = new String[]{"Sala Ejecutiva A", "Sala Reuniones B", "Sala Clientes C", "Sala Conferencias D"};
        this.capacidadesSalas = new int[]{5, 10, 15, 20};
        this.idEmpleadoSalas = new String[]{"", "", "", ""};
        this.personasAsignadasSalas = new int[]{0, 0, 0, 0};

        this.cantidadCubiculos = 4;
        this.reservasCubiculos = new String[10][9];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 9; j++) {
                this.reservasCubiculos[i][j] = "";
            }
        }
    }

    //reservar sala
    public boolean reservarSala(int indiceSala, String idEmpleado, int cantidadPersonas) {
        if (idEmpleado == null || idEmpleado.trim().equals("")) {
            return false;
        }
        if (indiceSala < 0 || indiceSala >= nombresSalas.length) {
            return false;
        }
        if (!idEmpleadoSalas[indiceSala].equals("")) {
            return false;
        }
        if (cantidadPersonas <= 0 || cantidadPersonas > capacidadesSalas[indiceSala]) {
            return false;
        }
        idEmpleadoSalas[indiceSala] = idEmpleado.trim();
        personasAsignadasSalas[indiceSala] = cantidadPersonas;
        return true;
    }

    //liberar sala
    public boolean liberarSala(int indiceSala) {
        if (indiceSala < 0 || indiceSala >= nombresSalas.length) {
            return false;
        }
        if (idEmpleadoSalas[indiceSala].equals("")) {
            return false;
        }
        idEmpleadoSalas[indiceSala] = "";
        personasAsignadasSalas[indiceSala] = 0;
        return true;
    }

    //cambiar capacidad
    public void modificarCapacidadSala(int indiceSala, int nuevaCapacidad) {
        if (indiceSala >= 0 && indiceSala < capacidadesSalas.length && nuevaCapacidad > 0) {
            capacidadesSalas[indiceSala] = nuevaCapacidad;
        }
    }

    //reservar cubiculo
    public boolean reservarCubiculo(int indiceCubiculo, int indiceHora, String idEmpleado) {
        if (idEmpleado == null || idEmpleado.trim().equals("")) {
            return false;
        }
        if (indiceCubiculo < 0 || indiceCubiculo >= cantidadCubiculos || indiceHora < 0 || indiceHora >= 9) {
            return false;
        }
        if (!reservasCubiculos[indiceCubiculo][indiceHora].equals("")) {
            return false;
        }
        reservasCubiculos[indiceCubiculo][indiceHora] = idEmpleado.trim();
        return true;
    }

    //liberar cubiculo
    public boolean liberarCubiculo(int indiceCubiculo, int indiceHora) {
        if (indiceCubiculo < 0 || indiceCubiculo >= cantidadCubiculos || indiceHora < 0 || indiceHora >= 9) {
            return false;
        }
        if (reservasCubiculos[indiceCubiculo][indiceHora].equals("")) {
            return false;
        }
        reservasCubiculos[indiceCubiculo][indiceHora] = "";
        return true;
    }

    //cambiar cantidad de cubiculos
    public void modificarCantidadCubiculos(int nuevaCantidad) {
        if (nuevaCantidad >= 1 && nuevaCantidad <= 10) {
            this.cantidadCubiculos = nuevaCantidad;
        }
    }

    //getters y setters
    public String[] getNombresSalas() {
        return nombresSalas;
    }

    public int[] getCapacidadesSalas() {
        return capacidadesSalas;
    }

    public String[] getIdEmpleadoSalas() {
        return idEmpleadoSalas;
    }

    public int[] getPersonasAsignadasSalas() {
        return personasAsignadasSalas;
    }

    public String[][] getReservasCubiculos() {
        return reservasCubiculos;
    }

    public int getCantidadCubiculos() {
        return cantidadCubiculos;
    }
}
