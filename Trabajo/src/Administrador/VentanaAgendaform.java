/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Administrador;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author mathi
 */
public class VentanaAgendaform extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaAgendaform.class.getName());

    private GestionCanchas gc;
    private Agenda agenda;

    /**
     * Creates new form VentanaAgendaform
     */
    public VentanaAgendaform(GestionCanchas gc, GestionReservas gr) {
        initComponents();
        this.gc = gc;
        this.agenda = new Agenda(gr);

        setTitle("Agenda diaria de canchas");
        setResizable(false);

        // Tamaño de la ventana (área útil): el que ocupan los componentes del diseñador
        getContentPane().setPreferredSize(new Dimension(640, 500));
        pack();
        setLocationRelativeTo(null);

        // Canchas en el combo
        jComboBox1.setModel(new DefaultComboBoxModel<>());
        for (int i = 0; i < gc.getCantidad(); i++) {
            Cancha c = gc.obtener(i);
            jComboBox1.addItem(c.getNombre() + " - " + c.getTipo());
        }

        jButton1.setMnemonic('C');
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        estilizarTabla();
    }

    // ---------- Estilo de la tabla ----------

    private void estilizarTabla() {
        jTable1.setRowHeight(24);
        jTable1.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        jTable1.setGridColor(new Color(214, 228, 247));
        jTable1.setSelectionBackground(new Color(204, 224, 255));
        jTable1.setSelectionForeground(Color.BLACK);
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.getTableHeader().setPreferredSize(new Dimension(0, 30));
        jTable1.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            {
                setHorizontalAlignment(CENTER);
                setOpaque(true);
            }

            @Override
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                setBackground(new Color(45, 123, 220));
                setForeground(Color.WHITE);
                setFont(new Font("Segoe UI", Font.BOLD, 14));
                return this;
            }
        });
        // Celdas centradas; la columna Estado va en color según la disponibilidad
        jTable1.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            {
                setHorizontalAlignment(CENTER);
            }

            @Override
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                setFont(new Font("Segoe UI", col == 1 ? Font.BOLD : Font.PLAIN, 14));
                if (!sel) {
                    setBackground(Color.WHITE);
                }
                setForeground(Color.BLACK);
                if (col == 1 && v != null) {
                    String estado = v.toString();
                    if (estado.equals("Libre")) {
                        setForeground(new Color(30, 130, 60));
                    } else if (estado.equals("Ocupada")) {
                        setForeground(new Color(200, 40, 40));
                    } else {
                        setForeground(new Color(200, 120, 0));
                    }
                }
                return this;
            }
        });
    }

    // ---------- Lógica (igual que VentanaAgenda) ----------

    private Fecha leerFecha() {
        try {
            Fecha f = new Fecha(Integer.parseInt(jTextField1.getText().trim()),
                    Integer.parseInt(jTextField2.getText().trim()),
                    Integer.parseInt(jTextField3.getText().trim()));
            return f.esValida() ? f : null;
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private void consultar() {
        if (jComboBox1.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "No hay canchas registradas.");
            return;
        }
        Fecha dia = leerFecha();
        if (dia == null) {
            JOptionPane.showMessageDialog(this, "La fecha no es válida. Use día, mes y año en números.");
            return;
        }
        Cancha c = gc.obtener(jComboBox1.getSelectedIndex());
        String[][] datos = agenda.tablaDia(c, dia);
        String[] columnas = {"Horario", "Estado", "Reserva N°"};
        jTable1.setModel(new DefaultTableModel(datos, columnas) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        });
        jLabel4.setText("Fecha " + dia + " - horas libres: " + agenda.horasLibres(c, dia) + " de " + datos.length);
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
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(242, 247, 255));
        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel1.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/calendario_36.png"))); // NOI18N
        jLabel1.setText("Agenda diaria de canchas");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(35, 22, 420, 44);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(-10, -10, 660, 76);

        jPanel2.setBackground(new java.awt.Color(242, 247, 255));
        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Cancha:");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(60, 16, 70, 24);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1" }));
        jComboBox1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel2.add(jComboBox1);
        jComboBox1.setBounds(135, 14, 300, 28);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Fecha (dd mm aaaa):");
        jPanel2.add(jLabel3);
        jLabel3.setBounds(60, 58, 150, 24);

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField1.setText("29");
        jTextField1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.add(jTextField1);
        jTextField1.setBounds(215, 57, 40, 26);

        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField2.setText("11");
        jTextField2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.add(jTextField2);
        jTextField2.setBounds(263, 57, 40, 26);

        jTextField3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField3.setText("2026");
        jTextField3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.add(jTextField3);
        jTextField3.setBounds(311, 57, 64, 26);

        jButton1.setBackground(new java.awt.Color(52, 139, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/buscar_28.png"))); // NOI18N
        jButton1.setText("Consultar");
        jButton1.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel2.add(jButton1);
        jButton1.setBounds(395, 52, 140, 36);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(20, 80, 600, 100);

        jScrollPane1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Horario", "Estado", "Reserva N°"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 196, 600, 236);

        jPanel3.setBackground(new java.awt.Color(242, 247, 255));
        jPanel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel3.setLayout(null);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Seleccione una cancha y una fecha.");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(0, 0, 598, 38);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(20, 444, 600, 40);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        consultar();
    }//GEN-LAST:event_jButton1ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    // End of variables declaration//GEN-END:variables
}
