/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Administrador;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author mathi
 */
public class VentanaReportesform extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaReportesform.class.getName());

    private Reportes reportes;
    private Fecha desde;
    private Fecha hasta;

    public VentanaReportesform(Reportes reportes) {
        initComponents();
        this.reportes = reportes;

        setTitle("Reportes Gerenciales");
        setResizable(false);

        getContentPane().setPreferredSize(new Dimension(900, 530));
        pack();
        setLocationRelativeTo(null);

        jScrollPane1.getViewport().setBackground(Color.WHITE);
        estilizarTabla();
    }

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
        
        jTable1.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                Object primera = t.getValueAt(row, 0);
                boolean total = primera != null && "TOTAL".equalsIgnoreCase(primera.toString().trim());
                setFont(new Font("Segoe UI", total ? Font.BOLD : Font.PLAIN, 14));
                if (!sel) {
                    setBackground(total ? new Color(228, 238, 252) : Color.WHITE);
                }
                return this;
            }
        });
    }

    private Fecha leerFecha(JTextField txtDia, JTextField txtMes, JTextField txtAnio) {
        try {
            Fecha f = new Fecha(Integer.parseInt(txtDia.getText().trim()),
                    Integer.parseInt(txtMes.getText().trim()),
                    Integer.parseInt(txtAnio.getText().trim()));
            return f.esValida() ? f : null;
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private boolean leerRango() {
        desde = leerFecha(jTextField1, jTextField2, jTextField3);
        if (desde == null) {
            JOptionPane.showMessageDialog(this, "La fecha 'Desde' no es valida (use dia, mes y anio en numeros).");
            return false;
        }
        hasta = leerFecha(jTextField4, jTextField5, jTextField6);
        if (hasta == null) {
            JOptionPane.showMessageDialog(this, "La fecha 'Hasta' no es valida (use dia, mes y anio en numeros).");
            return false;
        }
        if (desde.valor() > hasta.valor()) {
            JOptionPane.showMessageDialog(this, "La fecha 'Desde' no puede ser posterior a 'Hasta'.");
            return false;
        }
        return true;
    }

    private void mostrar(String titulo, String[] columnas, String[][] datos) {
        jTable1.setModel(new DefaultTableModel(datos, columnas) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        });
        jLabel4.setText(titulo);
    }

    private void reporteOcupacion() {
        if (leerRango()) {
            mostrar("Ocupacion por cancha del " + desde + " al " + hasta
                    + " (" + Fecha.diasEntre(desde, hasta) + " dias, " + Reportes.HORAS_ATENCION_DIA + " h/dia)",
                    reportes.columnasOcupacion(), reportes.ocupacionPorCancha(desde, hasta));
        }
    }

    private void reporteProductividad() {
        mostrar("Productividad del personal (historico)",
                reportes.columnasProductividad(), reportes.productividadPersonal());
    }

    private void reporteJugadores() {
        mostrar("Jugadores con mayor cantidad de reservas finalizadas",
                reportes.columnasJugadoresTop(), reportes.jugadoresTop());
    }

    private void reporteIngresos() {
        if (leerRango()) {
            mostrar("Ingresos del " + desde + " al " + hasta,
                    reportes.columnasIngresos(), reportes.ingresos(desde, hasta));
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
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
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
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/reporte_36.png"))); // NOI18N
        jLabel1.setText("Reportes Gerenciales");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(35, 22, 400, 44);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(-10, -10, 920, 76);

        jPanel2.setBackground(new java.awt.Color(242, 247, 255));
        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Desde (dd mm aaaa):");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(68, 16, 150, 24);

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField1.setText("01");
        jTextField1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.add(jTextField1);
        jTextField1.setBounds(223, 15, 40, 26);

        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField2.setText("11");
        jTextField2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.add(jTextField2);
        jTextField2.setBounds(271, 15, 40, 26);

        jTextField3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField3.setText("2026");
        jTextField3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.add(jTextField3);
        jTextField3.setBounds(319, 15, 64, 26);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Hasta (dd mm aaaa):");
        jPanel2.add(jLabel3);
        jLabel3.setBounds(478, 16, 150, 24);

        jTextField4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField4.setText("30");
        jTextField4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.add(jTextField4);
        jTextField4.setBounds(633, 15, 40, 26);

        jTextField5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField5.setText("11");
        jTextField5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.add(jTextField5);
        jTextField5.setBounds(681, 15, 40, 26);

        jTextField6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField6.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField6.setText("2026");
        jTextField6.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel2.add(jTextField6);
        jTextField6.setBounds(729, 15, 64, 26);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(20, 80, 860, 56);

        jButton1.setBackground(new java.awt.Color(52, 139, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/calendario_blanco.png"))); // NOI18N
        jButton1.setText("Ocupación por cancha");
        jButton1.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        jButton1.addActionListener(this::jButton1ActionPerformed);
        getContentPane().add(jButton1);
        jButton1.setBounds(20, 148, 205, 42);

        jButton2.setBackground(new java.awt.Color(52, 139, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/persona_blanco.png"))); // NOI18N
        jButton2.setText("Productividad del personal");
        jButton2.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        jButton2.addActionListener(this::jButton2ActionPerformed);
        getContentPane().add(jButton2);
        jButton2.setBounds(238, 148, 205, 42);

        jButton3.setBackground(new java.awt.Color(52, 139, 255));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/grupo_blanco.png"))); // NOI18N
        jButton3.setText("Jugadores top");
        jButton3.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        jButton3.addActionListener(this::jButton3ActionPerformed);
        getContentPane().add(jButton3);
        jButton3.setBounds(456, 148, 205, 42);

        jButton4.setBackground(new java.awt.Color(52, 139, 255));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/reporte_blanco.png"))); // NOI18N
        jButton4.setText("Ingresos");
        jButton4.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        jButton4.addActionListener(this::jButton4ActionPerformed);
        getContentPane().add(jButton4);
        jButton4.setBounds(674, 148, 205, 42);

        jScrollPane1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo", "Cancha", "Tipo", "Horas reservadas", "Horas disponibles", "% Ocupacion"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 200, 860, 260);

        jPanel3.setBackground(new java.awt.Color(242, 247, 255));
        jPanel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));
        jPanel3.setLayout(null);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Elija un reporte. Ocupación e Ingresos usan el rango de fechas.");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(0, 0, 858, 38);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(20, 472, 860, 40);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        reporteOcupacion();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        reporteProductividad();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        reporteJugadores();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        reporteIngresos();
    }//GEN-LAST:event_jButton4ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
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
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    // End of variables declaration//GEN-END:variables
}
