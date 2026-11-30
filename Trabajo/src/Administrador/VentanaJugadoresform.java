/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Administrador;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author mathi
 */
public class VentanaJugadoresform extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaJugadoresform.class.getName());

    private ControlAcceso ca;
    private GestionJugador gj;

    public VentanaJugadoresform(ControlAcceso ca, GestionJugador gj) {
        this.ca = ca;
        this.gj = gj;
        initComponents();
        configurar();
        setTitle("Jugadores");
        setSize(700, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    }

    private void configurar() {
        jComboBox1.setModel(new DefaultComboBoxModel<>(new String[]{"Regular", "Frecuente"}));
        jButton1.addActionListener(e -> registrar());
        jButton2.addActionListener(e -> modificar());
        jButton3.addActionListener(e -> eliminar());
        jButton4.addActionListener(e -> limpiar());
        jButton5.addActionListener(e -> buscar());
        actualizarTabla();
    }

    private Jugador leerJugador() {
        try {
            int dni = Integer.parseInt(jTextField1.getText().trim());
            int telefono = Integer.parseInt(jTextField3.getText().trim());
            String nombres = jTextField2.getText().trim();
            String apellidos = jTextField4.getText().trim();
            String correo = jTextField5.getText().trim();
            if (jComboBox1.getSelectedItem().equals("Frecuente")) {
                return new JugadorFrecuente(dni, telefono, nombres, apellidos, correo);
            }
            return new JugadorRegular(dni, telefono, nombres, apellidos, correo);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private void registrar() {
        Jugador x = leerJugador();
        if (x == null) {
            mostrarError("DNI y teléfono deben ser números.");
            return;
        }
        gj.IngresarJugador(x);
        mostrarResultado();
        if (gj.BuscarJugador(x.getDni()) == x) {
            limpiar();
        }
    }

    private void modificar() {
        int dniActual = leerDniSeleccionado();
        if (dniActual < 0) {
            return;
        }
        Jugador x = leerJugador();
        if (x == null) {
            mostrarError("DNI y teléfono deben ser números.");
            return;
        }
        gj.ModificarJugador(dniActual, x);
        mostrarResultado();
    }

    private void eliminar() {
        int dni = leerDniSeleccionado();
        if (dni < 0) {
            return;
        }
        int op = JOptionPane.showConfirmDialog(this,
                "¿Eliminar al jugador con DNI " + dni + "?", "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);
        if (op != JOptionPane.YES_OPTION) {
            return;
        }
        gj.EliminarJugador(dni);
        mostrarResultado();
        limpiar();
    }

    private void buscar() {
        int dni = leerDniSeleccionado();
        if (dni < 0) {
            return;
        }
        Jugador j = gj.BuscarJugador(dni);
        if (j == null) {
            mostrarError("No se encontró un jugador con ese DNI.");
            return;
        }
        jTextField2.setText(j.getNombres());
        jTextField3.setText(String.valueOf(j.getTelefono()));
        jTextField4.setText(j.getApellidos());
        jTextField5.setText(j.getCorreo());
        jComboBox1.setSelectedItem(j instanceof JugadorFrecuente ? "Frecuente" : "Regular");
    }

    private int leerDniSeleccionado() {
        try {
            return Integer.parseInt(jTextField1.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarError("Escriba el DNI del jugador (solo números).");
            return -1;
        }
    }

    private void limpiar() {
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField5.setText("");
        jComboBox1.setSelectedIndex(0);
        jTextField1.requestFocus();
    }

    private void mostrarResultado() {
        JOptionPane.showMessageDialog(this, gj.getUltimoMensaje());
        actualizarTabla();
    }

    private void mostrarError(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void actualizarTabla() {
        String[] columnas = {"DNI", "Nombres", "Apellidos", "Teléfono", "Correo", "Tipo"};
        String[][] datos = new String[gj.getCantidad()][columnas.length];
        for (int i = 0; i < gj.getCantidad(); i++) {
            Jugador j = gj.obtener(i);
            datos[i][0] = String.valueOf(j.getDni());
            datos[i][1] = j.getNombres();
            datos[i][2] = j.getApellidos();
            datos[i][3] = String.valueOf(j.getTelefono());
            datos[i][4] = j.getCorreo();
            datos[i][5] = (j instanceof JugadorFrecuente) ? "Frecuente" : "Regular";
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
        jLabel7 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jTextField5 = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(242, 247, 255));
        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/balon_48.png"))); // NOI18N
        jLabel7.setText("Jugadores");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(jLabel7)
                .addContainerGap(576, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(44, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addContainerGap())
        );

        getContentPane().add(jPanel1);
        jPanel1.setBounds(-30, -40, 770, 100);

        jPanel2.setBackground(new java.awt.Color(242, 247, 255));
        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.setLayout(null);

        jLabel1.setText("DNI:");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(77, 10, 23, 16);

        jLabel2.setText("Nombres:");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(48, 38, 52, 16);

        jLabel3.setText("Teléfono:");
        jPanel2.add(jLabel3);
        jLabel3.setBounds(226, 10, 50, 16);

        jLabel4.setText("Apellidos:");
        jPanel2.add(jLabel4);
        jLabel4.setBounds(249, 38, 52, 16);

        jLabel5.setText("Tipo:");
        jPanel2.add(jLabel5);
        jLabel5.setBounds(266, 66, 27, 16);

        jLabel6.setText("Correo:");
        jPanel2.add(jLabel6);
        jLabel6.setBounds(61, 66, 39, 16);

        jTextField1.addActionListener(this::jTextField1ActionPerformed);
        jPanel2.add(jTextField1);
        jTextField1.setBounds(106, 7, 102, 22);
        jPanel2.add(jTextField2);
        jTextField2.setBounds(106, 35, 125, 22);

        jTextField3.addActionListener(this::jTextField3ActionPerformed);
        jPanel2.add(jTextField3);
        jTextField3.setBounds(288, 7, 97, 22);
        jPanel2.add(jTextField4);
        jTextField4.setBounds(307, 35, 129, 22);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel2.add(jComboBox1);
        jComboBox1.setBounds(311, 63, 80, 22);

        jTextField5.addActionListener(this::jTextField5ActionPerformed);
        jPanel2.add(jTextField5);
        jTextField5.setBounds(106, 63, 142, 22);

        jButton5.setBackground(new java.awt.Color(52, 139, 255));
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/buscar_28.png"))); // NOI18N
        jButton5.setText("Buscar");
        jButton5.addActionListener(this::jButton5ActionPerformed);
        jPanel2.add(jButton5);
        jButton5.setBounds(480, 30, 97, 50);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(20, 80, 640, 100);

        jButton1.setBackground(new java.awt.Color(52, 139, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/calendario_362 (5).png"))); // NOI18N
        jButton1.setText("Registrar");
        jButton1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        getContentPane().add(jButton1);
        jButton1.setBounds(70, 390, 110, 40);

        jButton2.setBackground(new java.awt.Color(52, 139, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/eliminar_24.png"))); // NOI18N
        jButton2.setText("Modificar");
        jButton2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        getContentPane().add(jButton2);
        jButton2.setBounds(340, 390, 110, 40);

        jButton4.setBackground(new java.awt.Color(52, 139, 255));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/limpiar_24.png"))); // NOI18N
        jButton4.setText("Limpiar");
        jButton4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        getContentPane().add(jButton4);
        jButton4.setBounds(480, 390, 110, 40);

        jPanel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        jTable1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombres", "Apellidos", "Teléfono", "Correo", "Tipo"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 638, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel3);
        jPanel3.setBounds(20, 190, 640, 180);

        jButton3.setBackground(new java.awt.Color(52, 139, 255));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/modificar_24.png"))); // NOI18N
        jButton3.setText("Eliminar");
        jButton3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        getContentPane().add(jButton3);
        jButton3.setBounds(210, 390, 110, 40);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jTextField5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField5ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    // End of variables declaration//GEN-END:variables
}
