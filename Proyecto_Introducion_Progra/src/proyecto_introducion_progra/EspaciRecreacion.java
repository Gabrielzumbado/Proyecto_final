/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_introducion_progra;

/**
 *
 * @author gabrielzumbadoortiz
 */
public class EspaciRecreacion {

    //atributos
    private String[][] reservasMesas;
    private String[] nombresCanchas;
    private int[] capacidadCanchas;
    private String[][] jugadoresCanchas;
    private int[] inscritosCanchas;

    //constructor
    public EspaciRecreacion() {
        this.reservasMesas = new String[2][16];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 16; j++) {
                this.reservasMesas[i][j] = "";
            }
        }
        this.nombresCanchas = new String[]{"Fútbol 1", "Fútbol 2", "Baloncesto", "Tenis 1", "Tenis 2"};
        this.capacidadCanchas = new int[]{12, 12, 10, 2, 2};
        this.jugadoresCanchas = new String[5][12];
        this.inscritosCanchas = new int[]{0, 0, 0, 0, 0};
    }

    //reservar mesa
    public boolean reservarMesa(int tipoMesa, int indiceTurno, String idEmpleado) {
        if (idEmpleado == null || idEmpleado.trim().equals("")) {
            return false;
        }
        if (tipoMesa < 0 || tipoMesa >= 2 || indiceTurno < 0 || indiceTurno >= 16) {
            return false;
        }
        if (!reservasMesas[tipoMesa][indiceTurno].equals("")) {
            return false;
        }
        reservasMesas[tipoMesa][indiceTurno] = idEmpleado.trim();
        return true;
    }

    //liberar mesa
    public boolean liberarMesa(int tipoMesa, int indiceTurno) {
        if (tipoMesa < 0 || tipoMesa >= 2 || indiceTurno < 0 || indiceTurno >= 16) {
            return false;
        }
        if (reservasMesas[tipoMesa][indiceTurno].equals("")) {
            return false;
        }
        reservasMesas[tipoMesa][indiceTurno] = "";
        return true;
    }

    //anotar en cancha
    public boolean reservarCancha(int indiceCancha, String idEmpleado) {
        if (idEmpleado == null || idEmpleado.trim().equals("")) {
            return false;
        }
        if (indiceCancha < 0 || indiceCancha >= 5) {
            return false;
        }
        if (inscritosCanchas[indiceCancha] >= capacidadCanchas[indiceCancha]) {
            return false;
        }
        for (int i = 0; i < inscritosCanchas[indiceCancha]; i++) {
            if (jugadoresCanchas[indiceCancha][i].equals(idEmpleado.trim())) {
                return false;
            }
        }
        jugadoresCanchas[indiceCancha][inscritosCanchas[indiceCancha]] = idEmpleado.trim();
        inscritosCanchas[indiceCancha]++;
        return true;
    }

    //salir de cancha
    public boolean liberarCancha(int indiceCancha, String idEmpleado) {
        if (idEmpleado == null || idEmpleado.trim().equals("")) {
            return false;
        }
        if (indiceCancha < 0 || indiceCancha >= 5) {
            return false;
        }
        int total = inscritosCanchas[indiceCancha];
        for (int i = 0; i < total; i++) {
            if (jugadoresCanchas[indiceCancha][i].equals(idEmpleado.trim())) {
                for (int j = i; j < total - 1; j++) {
                    jugadoresCanchas[indiceCancha][j] = jugadoresCanchas[indiceCancha][j + 1];
                }
                jugadoresCanchas[indiceCancha][total - 1] = null;
                inscritosCanchas[indiceCancha]--;
                return true;
            }
        }
        return false;
    }

    //getters y setters
    public String[][] getReservasMesas() {
        return reservasMesas;
    }

    public String[] getNombresCanchas() {
        return nombresCanchas;
    }

    public int[] getCapacidadCanchas() {
        return capacidadCanchas;
    }

    public String[][] getJugadoresCanchas() {
        return jugadoresCanchas;
    }

    public int[] getInscritosCanchas() {
        return inscritosCanchas;
    }
}
