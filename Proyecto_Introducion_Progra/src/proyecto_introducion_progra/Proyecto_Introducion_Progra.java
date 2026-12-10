/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_introducion_progra;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.Timer;

public class Proyecto_Introducion_Progra {

    //arranque
    public static void main(String[] args) {
        new VentanaMiProyecto().setVisible(true);
    }
}

class VentanaMiProyecto extends JFrame {

    //atributos
    private Parqueo parqueo;
    private Auditorio auditorio;
    private SalReunion salReunion;
    private EspaciRecreacion recreacion;
    private Empleado[] empleados;
    private int totalEmpleados;
    private JComboBox<String> comboEmpleados;
    private JTextArea areaPantalla;

    //constructor
    public VentanaMiProyecto() {
        this.parqueo = new Parqueo();
        this.auditorio = new Auditorio();
        this.salReunion = new SalReunion();
        this.recreacion = new EspaciRecreacion();
        this.empleados = new Empleado[50];
        this.totalEmpleados = 0;

        cargarEmpleados();
        armarVentana();
        mostrarResumen();
    }

    //empleados base
    private void cargarEmpleados() {
        agregarEmpleado("E01", "Carlos Mendez", true);
        agregarEmpleado("E02", "Laura Gomez", true);
        agregarEmpleado("E03", "Andres Vargas", false);
        agregarEmpleado("E04", "Sofia Castro", false);
    }

    //guardar empleado
    private void agregarEmpleado(String id, String nombre, boolean director) {
        if (totalEmpleados < empleados.length) {
            empleados[totalEmpleados] = new Empleado(id, nombre, director);
            totalEmpleados++;
        }
    }

    //empleado activo
    private Empleado empleadoActivo() {
        int idx = comboEmpleados.getSelectedIndex();
        if (idx >= 0 && idx < totalEmpleados) {
            return empleados[idx];
        }
        return null;
    }

    //texto a entero
    private int leerEntero(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (Exception ex) {
            return -9999;
        }
    }

    //letra a fila
    private int leerFila(String letra) {
        String[] letras = {"A", "B", "C", "D", "E", "F"};
        for (int i = 0; i < letras.length; i++) {
            if (letras[i].equalsIgnoreCase(letra)) {
                return i;
            }
        }
        return -1;
    }

    //interfaz
    private void armarVentana() {
        setTitle("Proyecto - Parqueo, Auditorio, Salas y Recreacion");
        setSize(980, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT));
        arriba.setBackground(new Color(24, 28, 34));

        JLabel lbl = new JLabel("Empleado:");
        lbl.setForeground(new Color(245, 184, 46));
        arriba.add(lbl);

        comboEmpleados = new JComboBox<String>();
        for (int i = 0; i < totalEmpleados; i++) {
            comboEmpleados.addItem(empleados[i].getId() + " - " + empleados[i].getNombre());
        }
        arriba.add(comboEmpleados);

        JButton btnResumen = new JButton("Actualizar Resumen");
        btnResumen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarResumen();
            }
        });
        arriba.add(btnResumen);
        add(arriba, BorderLayout.NORTH);

        areaPantalla = new JTextArea();
        areaPantalla.setEditable(false);
        areaPantalla.setBackground(new Color(28, 33, 40));
        areaPantalla.setForeground(new Color(230, 235, 240));
        areaPantalla.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JPanel centro = new JPanel(new BorderLayout());
        centro.add(new FranjaCarril(), BorderLayout.NORTH);
        centro.add(new JScrollPane(areaPantalla), BorderLayout.CENTER);
        add(centro, BorderLayout.CENTER);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("1. Parqueo", tabParqueo());
        tabs.addTab("2. Auditorio", tabAuditorio());
        tabs.addTab("3. Salas y Cubiculos", tabSalas());
        tabs.addTab("4. Recreacion", tabRecreacion());
        add(tabs, BorderLayout.SOUTH);
    }

    //tab parqueo
    private JPanel tabParqueo() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnCelda = new JButton("Ocupar Nivel (S1-S3)");
        JButton btnLiberarCelda = new JButton("Liberar Nivel");
        JButton btnDiaria = new JButton("Reserva Diaria");
        JButton btnMensual = new JButton("Reserva Mensual");
        JButton btnConfig = new JButton("Configurar (12345)");

        p.add(btnCelda);
        p.add(btnLiberarCelda);
        p.add(btnDiaria);
        p.add(btnMensual);
        p.add(btnConfig);

        btnCelda.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Empleado emp = empleadoActivo();
                String nivStr = JOptionPane.showInputDialog("Nivel (1=S1, 2=S2, 3=S3):");
                String filaStr = JOptionPane.showInputDialog("Fila (A-F):");
                String colStr = JOptionPane.showInputDialog("Columna (1-5):");
                String placa = JOptionPane.showInputDialog("Placa:");
                String pago = JOptionPane.showInputDialog("Pago:");
                String horasStr = JOptionPane.showInputDialog("Horas:");
                String discStr = JOptionPane.showInputDialog("Discapacitado? (si/no):");
                if (emp == null || nivStr == null || filaStr == null || colStr == null || placa == null || pago == null || horasStr == null) {
                    return;
                }
                int nivelIdx = leerEntero(nivStr) - 1;
                int fila = leerFila(filaStr.trim());
                int col = leerEntero(colStr) - 1;
                int horas = leerEntero(horasStr);
                if (placa.trim().equals("") || pago.trim().equals("") || horas <= 0) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "Datos invalidos.");
                    return;
                }
                boolean esDiscap = discStr != null && discStr.trim().equalsIgnoreCase("si");

                Veiculo v = parqueo.ocuparEnNivel(nivelIdx, fila, col, placa.trim(), pago.trim(), horas, emp.isEsDirector(), esDiscap);
                if (v == null) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "No disponible o reservado para D/E.");
                }
                mostrarResumen();
            }
        });

        btnLiberarCelda.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nivStr = JOptionPane.showInputDialog("Nivel (1=S1, 2=S2, 3=S3):");
                String filaStr = JOptionPane.showInputDialog("Fila (A-F):");
                String colStr = JOptionPane.showInputDialog("Columna (1-5):");
                if (nivStr == null || filaStr == null || colStr == null) {
                    return;
                }
                int nivelIdx = leerEntero(nivStr) - 1;
                int fila = leerFila(filaStr.trim());
                int col = leerEntero(colStr) - 1;
                if (!parqueo.liberarEnNivel(nivelIdx, fila, col)) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "Celda libre o invalida.");
                }
                mostrarResumen();
            }
        });

        btnDiaria.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String placa = JOptionPane.showInputDialog("Placa:");
                String pago = JOptionPane.showInputDialog("Pago:");
                String diasStr = JOptionPane.showInputDialog("Dias:");
                String fin = JOptionPane.showInputDialog("Fin de semana? (si/no):");
                if (placa == null || pago == null || diasStr == null) {
                    return;
                }
                int dias = leerEntero(diasStr);
                if (placa.trim().equals("") || pago.trim().equals("") || dias <= 0) {
                    return;
                }
                boolean esFin = fin != null && fin.trim().equalsIgnoreCase("si");
                Veiculo v = parqueo.registrarReservaDiari(placa.trim(), pago.trim(), dias, esFin);
                if (v == null) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "Sin espacio disponible.");
                }
                mostrarResumen();
            }
        });

        btnMensual.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String placa = JOptionPane.showInputDialog("Placa:");
                String pago = JOptionPane.showInputDialog("Pago:");
                String horasStr = JOptionPane.showInputDialog("Horas por dia:");
                String horario = JOptionPane.showInputDialog("Horario:");
                if (placa == null || pago == null || horasStr == null || horario == null) {
                    return;
                }
                int horas = leerEntero(horasStr);
                if (placa.trim().equals("") || pago.trim().equals("") || horario.trim().equals("") || horas <= 0) {
                    return;
                }
                Veiculo v = parqueo.registrarReservaMensual(placa.trim(), pago.trim(), horas, horario.trim());
                if (v == null) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "Sin espacio disponible.");
                }
                mostrarResumen();
            }
        });

        btnConfig.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String clave = JOptionPane.showInputDialog("Contrasena:");
                if (clave == null || !parqueo.validarContrasena(clave)) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "Contrasena incorrecta.");
                    return;
                }
                String ubi = JOptionPane.showInputDialog("Ubicacion:");
                String pisosStr = JOptionPane.showInputDialog("Cantidad de pisos:");
                String espStr = JOptionPane.showInputDialog("Espacios por piso:");
                if (ubi == null || pisosStr == null || espStr == null) {
                    return;
                }
                int pisos = leerEntero(pisosStr);
                int esp = leerEntero(espStr);
                if (ubi.trim().equals("") || pisos <= 0 || esp <= 0) {
                    return;
                }
                parqueo.configurarEspacios(ubi.trim(), pisos, esp);
                mostrarResumen();
            }
        });

        return p;
    }

    //tab auditorio
    private JPanel tabAuditorio() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnReservar = new JButton("Reservar Evento (10-15)");
        JButton btnCancelar = new JButton("Cancelar por ID");
        p.add(btnReservar);
        p.add(btnCancelar);

        btnReservar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = JOptionPane.showInputDialog("Evento:");
                String resp = JOptionPane.showInputDialog("Responsable:");
                String fecha = JOptionPane.showInputDialog("Fecha:");
                String iniStr = JOptionPane.showInputDialog("Hora inicio (10-14):");
                String finStr = JOptionPane.showInputDialog("Hora fin (11-15):");
                String persStr = JOptionPane.showInputDialog("Personas:");
                if (nombre == null || resp == null || fecha == null || iniStr == null || finStr == null || persStr == null) {
                    return;
                }
                int ini = leerEntero(iniStr);
                int fin = leerEntero(finStr);
                int pers = leerEntero(persStr);
                EventoAuditorio ev = auditorio.reEventoAuditorio(nombre.trim(), resp.trim(), fecha.trim(), ini, fin, pers);
                if (ev == null) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "No se pudo agendar (aforo o rango 10-15).");
                }
                mostrarResumen();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String idStr = JOptionPane.showInputDialog("ID evento:");
                if (idStr == null) {
                    return;
                }
                int id = leerEntero(idStr);
                if (!auditorio.cancelarEvento(id)) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "ID no encontrado.");
                }
                mostrarResumen();
            }
        });

        return p;
    }

    //tab salas
    private JPanel tabSalas() {
        JPanel box = new JPanel(new GridLayout(2, 1));

        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        final JComboBox<String> cbSala = new JComboBox<String>(salReunion.getNombresSalas());
        final JTextField txtPers = new JTextField("4", 3);
        JButton btnResSala = new JButton("Reservar Sala");
        JButton btnLibSala = new JButton("Liberar Sala");
        p1.add(cbSala);
        p1.add(new JLabel("Personas:"));
        p1.add(txtPers);
        p1.add(btnResSala);
        p1.add(btnLibSala);

        btnResSala.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Empleado emp = empleadoActivo();
                int pers = leerEntero(txtPers.getText());
                if (emp == null || !salReunion.reservarSala(cbSala.getSelectedIndex(), emp.getId(), pers)) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "Sala ocupada o supera capacidad.");
                }
                mostrarResumen();
            }
        });

        btnLibSala.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salReunion.liberarSala(cbSala.getSelectedIndex());
                mostrarResumen();
            }
        });

        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        final JTextField txtCub = new JTextField("1", 2);
        final JTextField txtHora = new JTextField("1", 2);
        JButton btnResCub = new JButton("Reservar Cubiculo");
        JButton btnLibCub = new JButton("Liberar Cubiculo");
        p2.add(new JLabel("Cubiculo (1-4):"));
        p2.add(txtCub);
        p2.add(new JLabel("Turno (1-9):"));
        p2.add(txtHora);
        p2.add(btnResCub);
        p2.add(btnLibCub);

        btnResCub.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Empleado emp = empleadoActivo();
                int c = leerEntero(txtCub.getText()) - 1;
                int h = leerEntero(txtHora.getText()) - 1;
                if (emp == null || !salReunion.reservarCubiculo(c, h, emp.getId())) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "Cubiculo o turno no disponible.");
                }
                mostrarResumen();
            }
        });

        btnLibCub.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int c = leerEntero(txtCub.getText()) - 1;
                int h = leerEntero(txtHora.getText()) - 1;
                salReunion.liberarCubiculo(c, h);
                mostrarResumen();
            }
        });

        box.add(p1);
        box.add(p2);
        return box;
    }

    //tab recreacion
    private JPanel tabRecreacion() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        final JComboBox<String> cbMesa = new JComboBox<String>(new String[]{"Ping-Pong 1", "Ping-Pong 2"});
        final JTextField txtTurno = new JTextField("1", 2);
        JButton btnResMesa = new JButton("Reservar Mesa");
        final JComboBox<String> cbCancha = new JComboBox<String>(recreacion.getNombresCanchas());
        JButton btnResCancha = new JButton("Anotar Cancha");
        JButton btnSalirCancha = new JButton("Salir Cancha");

        p.add(cbMesa);
        p.add(new JLabel("Turno (1-16):"));
        p.add(txtTurno);
        p.add(btnResMesa);
        p.add(cbCancha);
        p.add(btnResCancha);
        p.add(btnSalirCancha);

        btnResMesa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Empleado emp = empleadoActivo();
                int t = leerEntero(txtTurno.getText()) - 1;
                if (emp == null || !recreacion.reservarMesa(cbMesa.getSelectedIndex(), t, emp.getId())) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "Turno invalido u ocupado.");
                }
                mostrarResumen();
            }
        });

        btnResCancha.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Empleado emp = empleadoActivo();
                if (emp == null || !recreacion.reservarCancha(cbCancha.getSelectedIndex(), emp.getId())) {
                    JOptionPane.showMessageDialog(VentanaMiProyecto.this, "Cancha llena o ya anotado.");
                }
                mostrarResumen();
            }
        });

        btnSalirCancha.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Empleado emp = empleadoActivo();
                if (emp != null) {
                    recreacion.liberarCancha(cbCancha.getSelectedIndex(), emp.getId());
                }
                mostrarResumen();
            }
        });

        return p;
    }

    //resumen general
    private void mostrarResumen() {
        String texto = parqueo.obtenerReporteOcupacion() + "\n\n";
        texto += auditorio.obtenerReporteAuditorio() + "\n\n";

        texto += "=== SALAS DE REUNION ===\n";
        String[] salas = salReunion.getNombresSalas();
        String[] ids = salReunion.getIdEmpleadoSalas();
        for (int i = 0; i < salas.length; i++) {
            if (ids[i].equals("")) {
                texto += " - " + salas[i] + ": LIBRE\n";
            } else {
                texto += " - " + salas[i] + ": " + ids[i] + "\n";
            }
        }

        int cubOcupados = 0;
        String[][] matCub = salReunion.getReservasCubiculos();
        for (int i = 0; i < salReunion.getCantidadCubiculos(); i++) {
            for (int j = 0; j < 9; j++) {
                if (!matCub[i][j].equals("")) {
                    cubOcupados++;
                }
            }
        }
        texto += "\n=== CUBICULOS ===\n - Turnos ocupados: " + cubOcupados + "\n";

        texto += "\n=== CANCHAS ===\n";
        String[] canchas = recreacion.getNombresCanchas();
        int[] ins = recreacion.getInscritosCanchas();
        int[] cap = recreacion.getCapacidadCanchas();
        for (int i = 0; i < canchas.length; i++) {
            texto += " - " + canchas[i] + ": " + ins[i] + "/" + cap[i] + "\n";
        }

        int mesasOcupadas = 0;
        String[][] matMesas = recreacion.getReservasMesas();
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 16; j++) {
                if (!matMesas[i][j].equals("")) {
                    mesasOcupadas++;
                }
            }
        }
        texto += "\n=== MESAS PING-PONG ===\n - Turnos ocupados: " + mesasOcupadas + "\n";

        areaPantalla.setText(texto);
    }
}

class FranjaCarril extends JPanel {

    //atributos
    private int carX;
    private int dir;
    private Timer timer;

    //constructor
    public FranjaCarril() {
        this.carX = 25;
        this.dir = 4;
        setPreferredSize(new Dimension(980, 44));
        setBackground(new Color(24, 28, 34));

        this.timer = new Timer(55, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mover();
            }
        });
        this.timer.start();
    }

    //mover carro
    private void mover() {
        int w = getWidth();
        if (w <= 100) {
            return;
        }
        carX += dir;
        if (carX <= 20 || carX + 52 >= w - 20) {
            dir = -dir;
        }
        repaint();
    }

    //dibujar carril
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int w = getWidth();

        g.setColor(new Color(245, 184, 46));
        for (int x = 24; x < w - 30; x += 28) {
            g.fillRect(x, 21, 14, 3);
        }

        g.fillRoundRect(carX, 11, 48, 22, 8, 8);
        g.setColor(Color.BLACK);
        g.fillRect(carX + 10, 14, 24, 16);
    }
}
