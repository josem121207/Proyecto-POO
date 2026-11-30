/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Administrador;

/**
 *
 * @author mathi
 */

public class MenuPrincipalform extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MenuPrincipalform.class.getName());

    private ControlAcceso ca;
    private GestionCanchas gc;
    private GestionJugador gj;
    private GestionEmpleados ge;
    private GestionServicios gs;
    private GestionReservas gr;
    private Reportes rep;

    /**
     * Creates new form MenuPrincipalform
     */
    public MenuPrincipalform(ControlAcceso ca, GestionCanchas gc, GestionJugador gj,
            GestionEmpleados ge, GestionServicios gs, GestionReservas gr, Reportes rep) {
        initComponents();
        this.ca = ca;
        this.gc = gc;
        this.gj = gj;
        this.ge = ge;
        this.gs = gs;
        this.gr = gr;
        this.rep = rep;

        setAutoRequestFocus(true);
        setResizable(false);

        jLabel4.setVisible(false);
        jLabel1.setVisible(false);
        javax.swing.ImageIcon original = new javax.swing.ImageIcon(getClass().getResource("/imagenes/persona_140.png"));
        jButton2.setIcon(new javax.swing.ImageIcon(
                original.getImage().getScaledInstance(110, 110, java.awt.Image.SCALE_SMOOTH)));
        jButton2.setText("Personal");
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton2.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jButton2.setVerticalAlignment(javax.swing.SwingConstants.CENTER);
        jButton2.setIconTextGap(6);

        Empleados u = ca.getUsuarioActual();
        jLabel5.setText("Bienvenido " + u.getNombres() + " " + u.getApellidos() + " - " + u.getRol());

        javax.swing.JButton btnJugadores = crearBoton("Jugadores", "/imagenes/persona_26.png");
        javax.swing.JButton btnReservas = crearBoton("Reservas", "/imagenes/lista.png");
        javax.swing.JButton btnPartidos = crearBoton("Partidos", "/imagenes/engranaje.png");

        jButton1.addActionListener(e -> {
            if (permitido(ControlRol.CANCHAS)) {
                new VentanaCanchaform(ca, gc).setVisible(true);
            }
        });
        jButton4.addActionListener(e -> {
            if (permitido(ControlRol.AGENDA)) {
                new VentanaAgendaform(gc, gr).setVisible(true);
            }
        });
        jButton5.addActionListener(e -> {
            if (permitido(ControlRol.REPORTES)) {
                new VentanaReportesform(rep).setVisible(true);
            }
        });
        btnJugadores.addActionListener(e -> {
            if (permitido(ControlRol.JUGADORES)) {
                new VentanaJugadoresform(ca, gj).setVisible(true);
            }
        });
        btnReservas.addActionListener(e -> {
            if (permitido(ControlRol.RESERVAS)) {
                new VentanaReservasform(ca, gc, gj, gr).setVisible(true);
            }
        });
        btnPartidos.addActionListener(e -> {
            if (permitido(ControlRol.PARTIDOS)) {
                new VentanaPartidosform(ca, gr).setVisible(true);
            }
        });

        java.util.List<javax.swing.JButton> visibles = new java.util.ArrayList<>();
        agregarSiPuede(visibles, jButton2, ControlRol.PERSONAL);
        agregarSiPuede(visibles, jButton1, ControlRol.CANCHAS);
        agregarSiPuede(visibles, jButton3, ControlRol.SERVICIOS);
        agregarSiPuede(visibles, jButton4, ControlRol.AGENDA);
        agregarSiPuede(visibles, jButton5, ControlRol.REPORTES);
        agregarSiPuede(visibles, btnJugadores, ControlRol.JUGADORES);
        agregarSiPuede(visibles, btnReservas, ControlRol.RESERVAS);
        agregarSiPuede(visibles, btnPartidos, ControlRol.PARTIDOS);
        acomodar(visibles);

        getContentPane().setPreferredSize(new java.awt.Dimension(480, 470));
        pack();
        setLocationRelativeTo(null);
    }

    private javax.swing.JButton crearBoton(String texto, String icono) {
        javax.swing.JButton b = new javax.swing.JButton(texto);
        b.setFont(new java.awt.Font("Segoe UI", 1, 14));
        b.setIcon(new javax.swing.ImageIcon(getClass().getResource(icono)));
        b.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                new javax.swing.border.LineBorder(new java.awt.Color(77, 137, 222), 1, true),
                javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        getContentPane().add(b, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 10, 10));
        return b;
    }

    private void agregarSiPuede(java.util.List<javax.swing.JButton> lista, javax.swing.JButton b, String permiso) {
        boolean puede = ca.puedeAcceder(permiso);
        b.setVisible(puede);
        if (puede) {
            lista.add(b);
        }
    }

    private void acomodar(java.util.List<javax.swing.JButton> visibles) {
        boolean hayPersonal = visibles.contains(jButton2);
        int xIzq = hayPersonal ? 220 : 40;
        int xDer = hayPersonal ? 220 : 260;
        int ancho = hayPersonal ? 220 : 200;
        int[] filas = {80, 160, 240, 320};
        int col = 0;
        int fila = 0;
        for (javax.swing.JButton b : visibles) {
            if (b == jButton2) {
                continue;
            }
            getContentPane().remove(b);
            int x = hayPersonal ? xIzq : (col == 0 ? xIzq : xDer);
            getContentPane().add(b, new org.netbeans.lib.awtextra.AbsoluteConstraints(x, filas[fila], ancho, 60));
            if (hayPersonal) {
                fila++;
            } else {
                if (col == 0) {
                    col = 1;
                } else {
                    col = 0;
                    fila++;
                }
            }
        }
        if (hayPersonal) {
            getContentPane().remove(jButton2);
            getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 170, 160));
        }
        getContentPane().remove(jButton6);
        getContentPane().add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 400, 420, 40));
    }

    private boolean permitido(String opcion) {
        if (!ca.puedeAcceder(opcion)) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Acceso denegado: su rol no tiene permiso para esta función.");
            return false;
        }
        return true;
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/avatar.png"))); // NOI18N

        jLabel2.setText("jLabel2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAutoRequestFocus(false);
        setBackground(new java.awt.Color(255, 255, 255));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(97, 161, 237), 1, true));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/grupo_26.png"))); // NOI18N
        jLabel5.setText("Bienvenido");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel5)
                .addContainerGap(343, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addContainerGap())
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -10, 490, 50));

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/calendario_reloj_26.png"))); // NOI18N
        jButton1.setText("Canchas y tarifas");
        jButton1.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(77, 137, 222), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 80, 220, 60));

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/cubo_26.png"))); // NOI18N
        jButton3.setText("Servicios y paquetes");
        jButton3.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(77, 137, 222), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        jButton3.addActionListener(this::jButton3ActionPerformed);
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 160, 220, 60));

        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/calendario_reloj_26.png"))); // NOI18N
        jButton4.setText("Agenda de canchas");
        jButton4.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(77, 137, 222), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 240, 200, 60));

        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/reporte_26.png"))); // NOI18N
        jButton5.setText("Reportes");
        jButton5.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(77, 137, 222)), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 240, 190, 60));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Personal");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 200, 90, 20));

        jButton6.setBackground(new java.awt.Color(45, 123, 220));
        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/cerrar_26.png"))); // NOI18N
        jButton6.setText("Cerrar sesión");
        jButton6.addActionListener(this::jButton6ActionPerformed);
        getContentPane().add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 320, 400, 40));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/persona_140.png"))); // NOI18N
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 80, 140, 120));

        jButton2.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(77, 137, 222), 1, true), javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        jButton2.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        jButton2.setVerifyInputWhenFocusTarget(false);
        jButton2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jButton2.addActionListener(this::jButton2ActionPerformed);
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 170, 160));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (permitido(ControlRol.PERSONAL)) {
            new VentanaPersonalform(ca, ge).setVisible(true);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        ca.cerrarSesion();
        dispose();
        new VentanaLoginForm(ca, gc, gj, ge, gs, gr, rep).setVisible(true);
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        if (permitido(ControlRol.SERVICIOS)) {
            new VentanaServiciosform(ca, gs).setVisible(true);
        }
    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
