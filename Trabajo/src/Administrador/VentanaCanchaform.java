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
public class VentanaCanchaform extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaCanchaform.class.getName());

    private ControlAcceso ca;
    private GestionCanchas gc;

    public VentanaCanchaform(ControlAcceso ca, GestionCanchas gc) {
        initComponents();
        this.ca = ca;
        this.gc = gc;

        setTitle("Gestión de canchas");
        setResizable(false);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        // Opciones de los combos
        jComboBox1.setModel(new DefaultComboBoxModel<>(new String[]{"Fútbol 5", "Fútbol 7", "Fútbol 11"}));
        jComboBox2.setModel(new DefaultComboBoxModel<>(new String[]{"Disponible", "Ocupada", "En Mantenimiento"}));

        // ====== TAMAÑO DE LA VENTANA: el mismo que en el diseñador (área útil) ======
        int ancho = 713;
        int alto = 446;

        // Si el panel del formulario necesita más ancho (para que no se corte el botón de buscar),
        // se ensancha el panel y la ventana lo justo.
        int anchoPanel2 = Math.max(690, jPanel2.getPreferredSize().width);
        jPanel2.setBounds(10, 70, anchoPanel2, 80);
        ancho = Math.max(ancho, anchoPanel2 + 23);

        // La tabla ocupa todo su panel
        jPanel3.removeAll();
        jPanel3.setLayout(new java.awt.BorderLayout());
        jPanel3.add(jScrollPane1, java.awt.BorderLayout.CENTER);
        jPanel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel3.setBounds(10, 160, ancho - 23, 210);

        // Título a todo el ancho
        jPanel1.setBounds(-10, -40, ancho + 60, 100);

        // Botones inferiores centrados (misma fila y tamaño del diseñador)
        int bw = 110, bh = 40, gap = 20;
        int x0 = (ancho - (4 * bw + 3 * gap)) / 2;
        jButton1.setBounds(x0, 390, bw, bh);
        jButton2.setBounds(x0 + (bw + gap), 390, bw, bh);
        jButton3.setBounds(x0 + 2 * (bw + gap), 390, bw, bh);
        jButton4.setBounds(x0 + 3 * (bw + gap), 390, bw, bh);

        getContentPane().setPreferredSize(new java.awt.Dimension(ancho, alto));
        pack();
        setLocationRelativeTo(null);

        // Tabla: columnas fijas y sin edición
        jTable1.setModel(new DefaultTableModel(
                new String[]{"Código", "Nombre", "Tipo", "Capacidad", "Tarifa (S/ por hora)", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        });
        jTable1.setBorder(null);
        jTable1.setRowHeight(24);
        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.getTableHeader().setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            {
                setHorizontalAlignment(CENTER);
                setOpaque(true);
            }

            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                setBackground(new java.awt.Color(45, 123, 220));
                setForeground(java.awt.Color.WHITE);
                setFont(new java.awt.Font("Segoe UI", 1, 14));
                return this;
            }
        });

        // Botones que no tienen evento generado en el Design
        jButton1.setMnemonic('R');
        jButton2.addActionListener(e -> modificar());
        jButton3.addActionListener(e -> eliminar());
        jButton4.addActionListener(e -> {
            limpiar();
            actualizarTabla();
        });

        actualizarTabla();
    }

    // ---------- Lectura del formulario ----------

    private Cancha leerCancha() {
        try {
            int cod = Integer.parseInt(jTextField1.getText().trim());
            int capacidad = Integer.parseInt(jTextField2.getText().trim());
            double tarifa = Double.parseDouble(jTextField4.getText().trim());
            String nombre = jTextField3.getText().trim();
            String tipo = jComboBox1.getSelectedItem().toString();
            String estado = jComboBox2.getSelectedItem().toString();
            if (tipo.equals("Fútbol 5")) {
                return new Futbol5(cod, capacidad, tarifa, nombre, tipo, estado);
            }
            if (tipo.equals("Fútbol 7")) {
                return new Futbol7(cod, capacidad, tarifa, nombre, tipo, estado);
            }
            return new Futbol11(cod, capacidad, tarifa, nombre, tipo, estado);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private int leerCodigo() {
        try {
            return Integer.parseInt(jTextField1.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarError("Escriba el código de la cancha (solo números).");
            return -1;
        }
    }

    // ---------- Acciones ----------

    private void registrar() {
        Cancha x = leerCancha();
        if (x == null) {
            mostrarError("Código y capacidad deben ser números enteros; la tarifa debe ser un número.");
            return;
        }
        gc.RegistrarCanchas(x);
        if (gc.BuscarCancha(x.getCod()) == x) {
            mostrarInfo("Cancha registrada de forma correcta");
            limpiar();
        }
        actualizarTabla();
    }

    private void modificar() {
        int cod = leerCodigo();
        if (cod < 0) {
            return;
        }
        Cancha actual = gc.BuscarCancha(cod);
        if (actual == null) {
            mostrarError("No se encontró la cancha a modificar.");
            return;
        }
        Cancha x = leerCancha();
        if (x == null) {
            mostrarError("Código y capacidad deben ser números enteros; la tarifa debe ser un número.");
            return;
        }
        if (!actual.getTipo().equals(x.getTipo())) {
            mostrarError("El tipo de cancha no se puede cambiar. Elimine la cancha y vuelva a registrarla.");
            return;
        }
        gc.ModificarCanchas(x);
        actualizarTabla();
    }

    private void eliminar() {
        int cod = leerCodigo();
        if (cod < 0) {
            return;
        }
        int op = JOptionPane.showConfirmDialog(this,
                "¿Eliminar la cancha con código " + cod + "?", "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);
        if (op != JOptionPane.YES_OPTION) {
            return;
        }
        gc.EliminarCanchas(cod);
        actualizarTabla();
        limpiar();
    }

    private void buscar() {
        cargarTabla(jTextField1.getText().trim(), jTextField3.getText().trim(),
                jTextField2.getText().trim());
        if (jTable1.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No se encontraron canchas con esos datos.");
        }
    }

    private void limpiar() {
        jTextField1.setText("");
        jTextField3.setText("");
        jTextField2.setText("");
        jTextField4.setText("");
        jComboBox1.setSelectedIndex(0);
        jComboBox2.setSelectedIndex(0);
        jTextField1.requestFocus();
    }

    private void mostrarError(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void mostrarInfo(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Confirmación", JOptionPane.INFORMATION_MESSAGE);
    }

    // ---------- Tabla ----------

    private void actualizarTabla() {
        cargarTabla("", "", "");
    }

    // Muestra las canchas cuyos datos contienen el texto indicado (vacío = todas)
    private void cargarTabla(String cod, String nombre, String capacidad) {
        DefaultTableModel m = (DefaultTableModel) jTable1.getModel();
        m.setRowCount(0);
        for (int i = 0; i < gc.getCantidad(); i++) {
            Cancha c = gc.obtener(i);
            if (!String.valueOf(c.getCod()).contains(cod)) {
                continue;
            }
            if (!c.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                continue;
            }
            if (!String.valueOf(c.getCap_max()).contains(capacidad)) {
                continue;
            }
            m.addRow(new Object[]{String.valueOf(c.getCod()), c.getNombre(), c.getTipo(),
                String.valueOf(c.getCap_max()), String.valueOf(c.getTarifa_base()), c.getEstado()});
        }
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
        jTextField1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jButton5 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(242, 247, 255));
        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/balon_48.png"))); // NOI18N
        jLabel7.setText("Gestión de canchas");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel7)
                .addContainerGap(525, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(44, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addContainerGap())
        );

        getContentPane().add(jPanel1);
        jPanel1.setBounds(-10, -40, 760, 100);

        jPanel2.setBackground(new java.awt.Color(242, 247, 255));
        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Código:");

        jTextField1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Capacidad:");

        jTextField2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        jTextField2.addActionListener(this::jTextField2ActionPerformed);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Nombre:");

        jTextField3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Tarifa base (S/ por hora):");

        jTextField4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        jTextField4.addActionListener(this::jTextField4ActionPerformed);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Tipo:");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Estado:");

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        jButton5.setBackground(new java.awt.Color(52, 167, 252));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/buscar_28.png"))); // NOI18N
        jButton5.setText("Buscar");
        jButton5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true));
        jButton5.addActionListener(this::jButton5ActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextField1)
                    .addComponent(jTextField2, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextField3))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBox2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, 97, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField4, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel2)
                                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel4)
                                .addComponent(jLabel6)
                                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10))
        );

        getContentPane().add(jPanel2);
        jPanel2.setBounds(10, 70, 690, 80);

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jTable1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo", "Nombre", "Tipo", "Capacidad", "Tarifa (S/ por hora)", "Estado"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 688, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 1, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel3);
        jPanel3.setBounds(10, 160, 690, 210);

        jButton1.setBackground(new java.awt.Color(52, 139, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/registrar_24.png"))); // NOI18N
        jButton1.setText("Registrar");
        jButton1.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        jButton1.addActionListener(this::jButton1ActionPerformed);
        getContentPane().add(jButton1);
        jButton1.setBounds(90, 390, 110, 40);

        jButton3.setBackground(new java.awt.Color(52, 139, 255));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/eliminar_24.png"))); // NOI18N
        jButton3.setText("Eliminar");
        jButton3.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        getContentPane().add(jButton3);
        jButton3.setBounds(480, 390, 110, 40);

        jButton4.setBackground(new java.awt.Color(52, 139, 255));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/limpiar_24.png"))); // NOI18N
        jButton4.setText("Limpiar");
        jButton4.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        getContentPane().add(jButton4);
        jButton4.setBounds(350, 390, 110, 40);

        jButton2.setBackground(new java.awt.Color(52, 139, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/modificar_24.png"))); // NOI18N
        jButton2.setText("Modificar");
        jButton2.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        getContentPane().add(jButton2);
        jButton2.setBounds(220, 390, 110, 40);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        registrar();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        jTextField4.requestFocus();
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        jComboBox2.requestFocus();
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        buscar();
    }//GEN-LAST:event_jButton5ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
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
    // End of variables declaration//GEN-END:variables
}
