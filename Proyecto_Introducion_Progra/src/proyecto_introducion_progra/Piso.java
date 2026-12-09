/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_introducion_progra;

/**
 *
 * @author gabrielzumbadoortiz
 */
public class Piso {
    //atributos
    private int numeroPiso;
    private int capacidaMaxima;
    private int espaciosOcupados;
    private Veiculo[] espacios;
    private String nombreNivel;
    private int filas;
    private int columnas;
    private String[][] mapa;
    private String[][] baseMapa;

    
    //Piso

    public Piso() {
        this.espaciosOcupados = 0;
    }
    
    //parametros del espacio

    public Piso(int numeroPiso, int capacidaMaxima, int espaciosOcupados, Veiculo[] espacios) {
        this.numeroPiso = numeroPiso;
        this.capacidaMaxima = capacidaMaxima;
        this.espaciosOcupados = espaciosOcupados;
        this.espacios =  new Veiculo[capacidaMaxima];
    }
    //constructor por nivel
    public Piso(int numeroPiso, String nombreNivel, int filas, int columnas) {
        this.numeroPiso = numeroPiso;
        this.nombreNivel = nombreNivel;
        this.filas = filas;
        this.columnas = columnas;
        this.capacidaMaxima = filas * columnas;
        this.espaciosOcupados = 0;
        this.espacios = new Veiculo[this.capacidaMaxima];
        this.mapa = new String[filas][columnas];
        this.baseMapa = new String[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                this.mapa[i][j] = "O";
                this.baseMapa[i][j] = "O";
            }
        }
    }

    public Piso(int numeroPiso, int capacidaMaxima) {
        this.numeroPiso = numeroPiso;
        this.capacidaMaxima = capacidaMaxima;
        this.espaciosOcupados = 0;
        this.espacios = new Veiculo[capacidaMaxima];
    }

   
    
    //getter y setters

    public int getNumeroPiso() {
        return numeroPiso;
    }

    public void setNumeroPiso(int numeroPiso) {
        this.numeroPiso = numeroPiso;
    }

    public int getCapacidaMaxima() {
        return capacidaMaxima;
    }

    public void setCapacidaMaxima(int capacidaMaxima) {
        this.capacidaMaxima = capacidaMaxima;
    }

    public int getEspaciosOcupados() {
        return espaciosOcupados;
    }

    public void setEspaciosOcupados(int espaciosOcupados) {
        this.espaciosOcupados = espaciosOcupados;
    }

    public Veiculo[] getEspacios() {
        return espacios;
    }

    public void setEspacios(Veiculo[] espacios) {
        this.espacios = espacios;
    }
    //campos libres
    public boolean hayDIsponibilidad(){
        return this.espaciosOcupados < this.capacidaMaxima;     
    }
    // asignar espacios 
    public boolean asignarVeiculo(Veiculo nuevoveiculo){
        for (int i = 0; i < this.espacios.length; i++) {
            if (this.espacios [i] == null) {
                this.espacios[i] = nuevoveiculo;
                this.espaciosOcupados++;
                return true;
            }
        }
        return false;
    }
    //reservar espacios
    public  boolean liberarveiculo(String placa){
        for (int i = 0; i < this.espacios.length; i++) {
            if (this.espacios[i] != null && this.espacios[i].getPlaca().equalsIgnoreCase(placa)){
                this.espacios[i] =null;
                this.espaciosOcupados--;
                return true;
            }
        }
        return false;
    }
    // porcentaje de espacio
    public double calcularPorcentajeOcupado(){
        if (this.capacidaMaxima == 0) {
            return 0;
        }
        return (this.espaciosOcupados * 100.0) / this.capacidaMaxima;
    }  
    //contardor de espacios
    public int contarEspaciosReservados(){
        int contador = 0;
        for (int i = 0; i < this.espacios.length; i++) {
            if(this.espacios[i] != null && !this.espacios[i].getReserva().equals("Normal")){
                contador++;
            } 
        }
       return contador; 
    }
        //marcar D o E
    public void marcarEspecial(int fila, int col, String tipo) {
        if (fila >= 0 && fila < filas && col >= 0 && col < columnas) {
            this.mapa[fila][col] = tipo;
            this.baseMapa[fila][col] = tipo;
        }
    }

    //ocupar celda
    public boolean ocuparCelda(int fila, int col, Veiculo v, boolean esDirector, boolean esDiscap) {
        if (fila < 0 || fila >= filas || col < 0 || col >= columnas) {
            return false;
        }
        String actual = this.mapa[fila][col];
        if (actual.equals("P")) {
            return false;
        }
        if (actual.equals("D") && !esDirector) {
            return false;
        }
        if (actual.equals("E") && !esDiscap) {
            return false;
        }
        this.mapa[fila][col] = "P";
        this.espacios[(fila * columnas) + col] = v;
        this.espaciosOcupados++;
        return true;
    }

    //liberar celda
    public boolean liberarCelda(int fila, int col) {
        if (fila < 0 || fila >= filas || col < 0 || col >= columnas) {
            return false;
        }
        if (this.mapa[fila][col].equals("P")) {
            this.mapa[fila][col] = this.baseMapa[fila][col];
            this.espacios[(fila * columnas) + col] = null;
            this.espaciosOcupados--;
            return true;
        }
        return false;
    }

    //texto matriz
    public String obtenerMatrizTexto() {
        if (this.mapa == null) {
            return "";
        }
        String[] letras = {"A", "B", "C", "D", "E", "F"};
        String txt = "Nivel " + this.nombreNivel + " (" + filas + "x" + columnas + ")\n";
        txt += "  |1|2|3|4|5|\n";
        for (int i = 0; i < filas; i++) {
            txt += letras[i] + " |";
            for (int j = 0; j < columnas; j++) {
                txt += this.mapa[i][j] + "|";
            }
            txt += "\n";
        }
        return txt;
    }

}
