/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_introducion_progra;

/**
 *
 * @author gabrielzumbadoortiz
 */

public class Parqueo {
    //atributos
    private String nombreParqueo;
    private String ubicacion;
    private Piso[] pisos;
    private double tarifaEntreSemana;
    private double tarifaFinSeman;
    private double tarifaMensula;
    private String contrasena;

    //constructor vacio
    public Parqueo() {
        this.nombreParqueo = "Parqueo torre sur";
        this.ubicacion = "Escazu";
        this.tarifaEntreSemana = 2500.0;
        this.tarifaFinSeman = 3500.0;
        this.tarifaMensula = 45000.0;
        this.contrasena = "12345";
        cargarNivelesBase();
    }

    //constructor parametros
    public Parqueo(String nombreParqueo, String ubicacion, int cantidadPisos, int espaciosPorPisos) {
        this.nombreParqueo = nombreParqueo;
        this.ubicacion = ubicacion;
        this.tarifaEntreSemana = 2500.0;
        this.tarifaFinSeman = 3500.0;
        this.tarifaMensula = 45000.0;
        this.contrasena = "12345";
        configurarEspacios(ubicacion, cantidadPisos, espaciosPorPisos);
    }

    //niveles S1 S2 S3
    private void cargarNivelesBase() {
        this.pisos = new Piso[3];
        this.pisos[0] = new Piso(1, "S1", 4, 5);
        this.pisos[1] = new Piso(2, "S2", 5, 5);
        this.pisos[2] = new Piso(3, "S3", 6, 5);

        this.pisos[0].marcarEspecial(0, 1, "D");
        this.pisos[0].marcarEspecial(3, 4, "D");
        this.pisos[0].marcarEspecial(3, 0, "E");
        this.pisos[0].marcarEspecial(3, 1, "E");
        this.pisos[0].marcarEspecial(3, 2, "E");

        this.pisos[1].marcarEspecial(0, 1, "D");
        this.pisos[1].marcarEspecial(4, 0, "E");
        this.pisos[1].marcarEspecial(4, 1, "E");
        this.pisos[1].marcarEspecial(4, 2, "E");

        this.pisos[2].marcarEspecial(0, 1, "D");
        this.pisos[2].marcarEspecial(5, 4, "D");
        this.pisos[2].marcarEspecial(5, 0, "E");
        this.pisos[2].marcarEspecial(5, 1, "E");
        this.pisos[2].marcarEspecial(5, 2, "E");
    }

    //getters y setters
    public String getNombreParqueo() {
        return nombreParqueo;
    }

    public void setNombreParqueo(String nombreParqueo) {
        this.nombreParqueo = nombreParqueo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Piso[] getPisos() {
        return pisos;
    }

    public void setPisos(Piso[] pisos) {
        this.pisos = pisos;
    }

    public double getTarifaEntreSemana() {
        return tarifaEntreSemana;
    }

    public void setTarifaEntreSemana(double tarifaEntreSemana) {
        this.tarifaEntreSemana = tarifaEntreSemana;
    }

    public double getTarifaFinSeman() {
        return tarifaFinSeman;
    }

    public void setTarifaFinSeman(double tarifaFinSeman) {
        this.tarifaFinSeman = tarifaFinSeman;
    }

    public double getTarifaMensula() {
        return tarifaMensula;
    }

    public void setTarifaMensula(double tarifaMensula) {
        this.tarifaMensula = tarifaMensula;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    //validar clave
    public boolean validarContrasena(String claveIngresada) {
        return this.contrasena.equals(claveIngresada);
    }

    //configurar pisos
    public void configurarEspacios(String ubicacion, int cantidadPisos, int espaciosPorPiso) {
        this.ubicacion = ubicacion;
        this.pisos = new Piso[cantidadPisos];
        for (int i = 0; i < cantidadPisos; i++) {
            this.pisos[i] = new Piso(i + 1, espaciosPorPiso);
        }
    }

    //validar configuracion
    public boolean estaConfigurado() {
        return this.pisos != null && this.pisos.length > 0;
    }

    //asignar primer piso
    public int asignarPrimerPiso(Veiculo veiculo) {
        if (!estaConfigurado()) {
            return -1;
        }
        for (int i = 0; i < this.pisos.length; i++) {
            if (this.pisos[i].hayDIsponibilidad()) {
                this.pisos[i].asignarVeiculo(veiculo);
                return this.pisos[i].getNumeroPiso();
            }
        }
        return -1;
    }

    //ocupar por nivel y celda
    public Veiculo ocuparEnNivel(int nivelIdx, int fila, int col, String placa, String formaPago, int tiempo, boolean esDirector, boolean esDiscap) {
        if (!estaConfigurado() || nivelIdx < 0 || nivelIdx >= this.pisos.length) {
            return null;
        }
        Veiculo nuevo = new Veiculo(placa, formaPago, tiempo, "Normal", "Entre semana", 0);
        nuevo.calcularMontoTotal(this.tarifaEntreSemana, this.tarifaFinSeman, this.tarifaMensula);
        if (this.pisos[nivelIdx].ocuparCelda(fila, col, nuevo, esDirector, esDiscap)) {
            return nuevo;
        }
        return null;
    }

    //liberar por nivel y celda
    public boolean liberarEnNivel(int nivelIdx, int fila, int col) {
        if (!estaConfigurado() || nivelIdx < 0 || nivelIdx >= this.pisos.length) {
            return false;
        }
        return this.pisos[nivelIdx].liberarCelda(fila, col);
    }

    //ingreso normal
    public Veiculo ingresoVeiculo(String placa, String formaPago, int tiempoEstimado) {
        Veiculo nuevo = new Veiculo(placa, formaPago, tiempoEstimado, "Normal", "Entre semana", 0);
        nuevo.calcularMontoTotal(this.tarifaEntreSemana, this.tarifaFinSeman, this.tarifaMensula);
        int piso = asignarPrimerPiso(nuevo);
        if (piso != -1) {
            return nuevo;
        }
        return null;
    }

    //reserva diaria
    public Veiculo registrarReservaDiari(String placa, String formaPago, int dias, boolean esFinDesemana) {
        String tipoDia = "Entre semana";
        double tarifa = this.tarifaEntreSemana;
        if (esFinDesemana) {
            tipoDia = "Fin de semana";
            tarifa = this.tarifaFinSeman;
        }
        double subtotal = tarifa * dias;
        double iva = subtotal * 0.13;
        double total = subtotal + iva;

        Veiculo reserva = new Veiculo(placa, formaPago, dias, "Reservado (Diaria)", tipoDia, total);
        int piso = asignarPrimerPiso(reserva);
        if (piso != -1) {
            return reserva;
        }
        return null;
    }

    //reserva mensual
    public Veiculo registrarReservaMensual(String placa, String formaPago, int horasDia, String horario) {
        double subtotal = this.tarifaMensula;
        double iva = subtotal * 0.13;
        double total = subtotal + iva;

        Veiculo mensual = new Veiculo(placa, formaPago, horasDia, "Reservado (Mensual)", horario, total);
        int piso = asignarPrimerPiso(mensual);
        if (piso != -1) {
            return mensual;
        }
        return null;
    }

    //reporte ocupacion
    public String obtenerReporteOcupacion() {
        if (!estaConfigurado()) {
            return "El parqueo aun no tiene pisos configurados.";
        }
        String reporte = "=== REPORTE DE OCUPACION - " + this.nombreParqueo + " ===\n"
                + "Ubicacion: " + this.ubicacion + "\n\n";

        int totalCapacidad = 0;
        int totalOcupados = 0;
        int totalReservados = 0;
        double ingresosTotales = 0;

        for (int i = 0; i < this.pisos.length; i++) {
            Piso p = this.pisos[i];
            int reservadosPiso = p.contarEspaciosReservados();
            int normalesPiso = p.getEspaciosOcupados() - reservadosPiso;

            totalCapacidad += p.getCapacidaMaxima();
            totalOcupados += p.getEspaciosOcupados();
            totalReservados += reservadosPiso;

            reporte += "Piso " + p.getNumeroPiso() + ": "
                    + p.getEspaciosOcupados() + "/" + p.getCapacidaMaxima()
                    + " ocupados (" + String.format("%.1f", p.calcularPorcentajeOcupado()) + "%) "
                    + "[Normales: " + normalesPiso + " | Reservados: " + reservadosPiso + "]\n";

            String matriz = p.obtenerMatrizTexto();
            if (!matriz.equals("")) {
                reporte += matriz;
            }

            Veiculo[] lista = p.getEspacios();
            for (int j = 0; j < lista.length; j++) {
                if (lista[j] != null) {
                    ingresosTotales += lista[j].getMontoTotal();
                    reporte += " -Espacio " + (j + 1) + ": Placa[" + lista[j].getPlaca()
                            + "] | Tipo: " + lista[j].getReserva()
                            + " | Total: ₡" + lista[j].getMontoTotal() + "\n";
                }
            }
            reporte += "\n";
        }

        double porcentajeGeneral = (totalOcupados * 100.0) / totalCapacidad;
        reporte += "Ocupacion General: " + totalOcupados + " de " + totalCapacidad
                + " (" + String.format("%.1f", porcentajeGeneral) + "%)\n"
                + "Total Espacios Reservados: " + totalReservados + "\n"
                + "Ingresos proyectados (con IVA): ₡" + ingresosTotales;

        return reporte;
    }

    //salida por placa
    public boolean registraSalidaVehiculo(String placa) {
        if (!estaConfigurado()) {
            return false;
        }
        for (int i = 0; i < this.pisos.length; i++) {
            if (this.pisos[i].liberarveiculo(placa)) {
                return true;
            }
        }
        return false;
    }
}
