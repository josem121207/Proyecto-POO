package Administrador;


import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author mathi
 */
public class VentanaReservasform extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaReservasform.class.getName());

    private ControlAcceso ca;
    private GestionCanchas gc;
    private GestionJugador gj;
    private GestionReservas gr;

    public VentanaReservasform(ControlAcceso ca, GestionCanchas gc, GestionJugador gj, GestionReservas gr) {
        this.ca = ca;
        this.gc = gc;
        this.gj = gj;
        this.gr = gr;
        initComponents();
        configurar();
        setTitle("Reservas");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        jPanel3.setBounds(20, 80, 940, 110);
        jPanel4.setBounds(20, 210, 940, 220);
        jPanel5.setBounds(20, 440, 940, 50);
        setSize(1000, 540);
        setLocationRelativeTo(null);
    }

    private void configurar() {
        DefaultComboBoxModel<String> modeloCanchas = new DefaultComboBoxModel<>();
        for (int i = 0; i < gc.getCantidad(); i++) {
            Cancha c = gc.obtener(i);
            modeloCanchas.addElement(c.getNombre() + " - " + c.getTipo());
        }
        jComboBox1.setModel(modeloCanchas);

        DefaultComboBoxModel<String> modeloHoras = new DefaultComboBoxModel<>();
        for (int h = Agenda.HORA_INICIO; h < Agenda.HORA_FIN - 1; h++) {
            modeloHoras.addElement((h < 10 ? "0" : "") + h + ":00");
        }
        jComboBox2.setModel(modeloHoras);

        jComboBox3.setModel(new DefaultComboBoxModel<>(new String[]{"1 hora", "2 horas", "3 horas"}));
        jComboBox4.setModel(new DefaultComboBoxModel<>(new String[]{"24", "12", "48", "72"}));

        jButton2.addActionListener(e -> confirmar());
        jButton3.addActionListener(e -> cancelar());
        jButton4.addActionListener(e -> actualizarTabla());

        actualizarTabla();
    }

    private void registrar() {
        if (jComboBox1.getSelectedIndex() < 0) {
            mostrarError("No hay canchas registradas.");
            return;
        }
        Jugador titular = buscarJugador(jTextField1.getText());
        if (titular == null) {
            mostrarError("No existe un jugador con ese DNI.");
            return;
        }
        Fecha f = Fecha.desdeTexto(jTextField2.getText().trim());
        if (f == null) {
            mostrarError("La fecha no es válida. Use dd/mm/aaaa.");
            return;
        }

        Cancha cancha = gc.obtener(jComboBox1.getSelectedIndex());
        int hora = Agenda.HORA_INICIO + jComboBox2.getSelectedIndex();
        int duracion = jComboBox3.getSelectedIndex() + 1;
        Reserva r = new Reserva(hora, duracion, f.toString(), cancha, titular);

        if (!agregarParticipantes(r, titular)) {
            return;
        }

        gr.RegistrarReserva(r, ca.getUsuarioActual());
        if (r.getNro() == 0) {
            mostrarError(gr.getUltimoMensaje());
        } else {
            JOptionPane.showMessageDialog(this, gr.getUltimoMensaje(), "Confirmación", JOptionPane.INFORMATION_MESSAGE);
        }
        actualizarTabla();
    }

    private void confirmar() {
        int nro = leerNro();
        if (nro < 0) {
            return;
        }
        gr.ConfirmarReserva(nro);
        mostrarResultado();
    }

    private void cancelar() {
        int nro = leerNro();
        if (nro < 0) {
            return;
        }
        int horas;
        try {
            horas = Integer.parseInt(jComboBox4.getSelectedItem().toString());
        } catch (NumberFormatException ex) {
            mostrarError("Las horas de anticipación deben ser un número.");
            return;
        }
        int op = JOptionPane.showConfirmDialog(this,
                "¿Cancelar la reserva N° " + nro + "?", "Confirmar cancelación",
                JOptionPane.YES_NO_OPTION);
        if (op != JOptionPane.YES_OPTION) {
            return;
        }
        gr.CancelarReserva(nro, horas);
        mostrarResultado();
    }

    private int leerNro() {
        try {
            return Integer.parseInt(jTextField4.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarError("Ingrese el N° de reserva (solo números).");
            return -1;
        }
    }

    private boolean agregarParticipantes(Reserva r, Jugador titular) {
        String texto = jTextField3.getText().trim();
        if (texto.equals("")) {
            return true;
        }
        String[] dnis = texto.split(",");
        for (int i = 0; i < dnis.length; i++) {
            try {
                int dni = Integer.parseInt(dnis[i].trim());
                if (dni == titular.getDni()) {
                    continue;
                }
                Jugador j = gj.BuscarJugador(dni);
                if (j == null) {
                    mostrarError("No existe un jugador con DNI " + dni + ".");
                    return false;
                }
                r.AgregarJugador(j);
            } catch (NumberFormatException ex) {
                mostrarError("Los participantes deben ser DNI en números, separados por coma.");
                return false;
            }
        }
        return true;
    }

    private Jugador buscarJugador(String texto) {
        try {
            return gj.BuscarJugador(Integer.parseInt(texto.trim()));
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private void mostrarResultado() {
        JOptionPane.showMessageDialog(this, gr.getUltimoMensaje());
        actualizarTabla();
    }

    private void mostrarError(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void actualizarTabla() {
        String[] columnas = {"N°", "Fecha", "Hora", "Cancha", "Titular", "Estado"};
        String[][] datos = new String[gr.getCantidad()][columnas.length];
        for (int i = 0; i < gr.getCantidad(); i++) {
            Reserva r = gr.obtener(i);
            datos[i][0] = String.valueOf(r.getNro());
            datos[i][1] = r.getFecha();
            datos[i][2] = (r.getHoraInicio() < 10 ? "0" : "") + r.getHoraInicio() + ":00";
            datos[i][3] = r.getCancha().getNombre();
            datos[i][4] = r.getTitular().getNombres() + " " + r.getTitular().getApellidos();
            datos[i][5] = r.getEstado();
        }
        jTable1.setModel(new DefaultTableModel(datos, columnas));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jProgressBar1 = new javax.swing.JProgressBar();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jComboBox3 = new javax.swing.JComboBox<>();
        jTextField2 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jComboBox4 = new javax.swing.JComboBox<>();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(242, 247, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(97, 161, 237)));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/calendario_362 (1).png"))); // NOI18N
        jLabel1.setText("Reservas");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(896, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(43, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        getContentPane().add(jPanel2);
        jPanel2.setBounds(-20, -40, 1120, 100);

        jPanel3.setBackground(new java.awt.Color(242, 247, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(97, 161, 237)));
        jPanel3.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("DNI del titular:");
        jPanel3.add(jLabel2);
        jLabel2.setBounds(160, 10, 82, 16);
        jPanel3.add(jTextField1);
        jTextField1.setBounds(260, 10, 107, 22);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("cancha:");
        jPanel3.add(jLabel3);
        jLabel3.setBounds(390, 10, 41, 16);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel3.add(jComboBox1);
        jComboBox1.setBounds(440, 10, 90, 22);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("hora:");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(400, 40, 28, 16);

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel3.add(jComboBox2);
        jComboBox2.setBounds(440, 40, 72, 22);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Duración:");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(540, 10, 53, 16);

        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel3.add(jComboBox3);
        jComboBox3.setBounds(610, 10, 78, 22);

        jTextField2.setToolTipText("");
        jTextField2.addActionListener(this::jTextField2ActionPerformed);
        jPanel3.add(jTextField2);
        jTextField2.setBounds(260, 40, 107, 22);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Fecha (dd/mm/aaaa):");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(130, 40, 116, 16);

        jTextField3.addActionListener(this::jTextField3ActionPerformed);
        jPanel3.add(jTextField3);
        jTextField3.setBounds(350, 80, 181, 22);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("Participantes (DNI, separados por coma):");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(120, 80, 224, 16);

        jButton1.setBackground(new java.awt.Color(52, 139, 255));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/calendario_362 (5).png"))); // NOI18N
        jButton1.setText("Registrar reserva");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel3.add(jButton1);
        jButton1.setBounds(560, 50, 144, 39);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(20, 80, 860, 110);

        jPanel5.setBackground(new java.awt.Color(242, 247, 255));
        jPanel5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel5.setLayout(null);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("N° de reserva:");
        jPanel5.add(jLabel8);
        jLabel8.setBounds(7, 17, 79, 16);
        jPanel5.add(jTextField4);
        jTextField4.setBounds(92, 14, 70, 22);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setText("Horas de anticipación:");
        jPanel5.add(jLabel9);
        jLabel9.setBounds(168, 17, 121, 16);

        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel5.add(jComboBox4);
        jComboBox4.setBounds(295, 14, 72, 22);

        jButton2.setBackground(new java.awt.Color(52, 139, 255));
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/calendario_362 (2).png"))); // NOI18N
        jButton2.setText("Confirmar (cobrar 50%)");
        jButton2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        jPanel5.add(jButton2);
        jButton2.setBounds(379, 7, 156, 36);

        jButton3.setBackground(new java.awt.Color(52, 139, 255));
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/calendario_362 (3).png"))); // NOI18N
        jButton3.setText("Cancelar reserva");
        jButton3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        jPanel5.add(jButton3);
        jButton3.setBounds(547, 7, 145, 36);

        jButton4.setBackground(new java.awt.Color(52, 139, 255));
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/calendario_362 (4).png"))); // NOI18N
        jButton4.setText("Actualizar lista");
        jButton4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        jButton4.addActionListener(this::jButton4ActionPerformed);
        jPanel5.add(jButton4);
        jButton4.setBounds(704, 7, 149, 36);

        getContentPane().add(jPanel5);
        jPanel5.setBounds(20, 440, 860, 50);

        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "Fecha", "Hora", "Cancha", "Titular", "Estado"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 858, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 218, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel4);
        jPanel4.setBounds(20, 210, 860, 220);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        registrar();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JProgressBar jProgressBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
}
