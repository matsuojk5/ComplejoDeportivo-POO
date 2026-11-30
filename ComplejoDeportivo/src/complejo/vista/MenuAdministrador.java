package complejo.vista;

import complejo.gestion.Sistema;

/**
 * Menú principal. Muestra solo las opciones permitidas para el rol (RF10).
 *
 * @author a
 */
public class MenuAdministrador extends javax.swing.JFrame {

    private String rol;

    /**
     * Creates new form MenuAdministrador
     */
    public MenuAdministrador() {
        this("Administrador");
    }

    public MenuAdministrador(String rol) {
        initComponents();
        this.rol = rol;
        jLabel1.setText("Menú " + rol);
        aplicarPermisos();
    }

    private void aplicarPermisos() {
        boolean esAdmin = rol.equals("Administrador");
        boolean esRecepcionista = rol.equals("Recepcionista");
        boolean esEncargado = rol.equals("Encargado de Cancha");

        btnEmpleados.setVisible(esAdmin);
        btnCanchas.setVisible(esAdmin);
        btnServicios.setVisible(esAdmin);
        btnPaquetes.setVisible(esAdmin);
        btnReportes.setVisible(esAdmin);
        btnJugadores.setVisible(esAdmin || esRecepcionista);
        btnFacturacion.setVisible(esAdmin || esRecepcionista);
        btnReservas.setVisible(esRecepcionista || esEncargado);
        btnAgenda.setVisible(true);
        pack();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnEmpleados = new javax.swing.JButton();
        btnFacturacion = new javax.swing.JButton();
        btnCanchas = new javax.swing.JButton();
        btnJugadores = new javax.swing.JButton();
        btnServicios = new javax.swing.JButton();
        btnPaquetes = new javax.swing.JButton();
        btnReservas = new javax.swing.JButton();
        btnAgenda = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Complejo Deportivo");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("Menú Administrador");

        btnEmpleados.setText("Gestionar empleados");
        btnEmpleados.addActionListener(this::btnEmpleadosActionPerformed);

        btnFacturacion.setText("Facturación");
        btnFacturacion.addActionListener(this::btnFacturacionActionPerformed);

        btnCanchas.setText("Gestionar canchas");
        btnCanchas.addActionListener(this::btnCanchasActionPerformed);

        btnJugadores.setText("Gestionar jugadores");
        btnJugadores.addActionListener(this::btnJugadoresActionPerformed);

        btnServicios.setText("Servicios adicionales");
        btnServicios.addActionListener(this::btnServiciosActionPerformed);

        btnPaquetes.setText("Paquetes promocionales");
        btnPaquetes.addActionListener(this::btnPaquetesActionPerformed);

        btnReservas.setText("Reservas y partidos");
        btnReservas.addActionListener(this::btnReservasActionPerformed);

        btnAgenda.setText("Agenda diaria de canchas");
        btnAgenda.addActionListener(this::btnAgendaActionPerformed);

        btnReportes.setText("Reportes gerenciales");
        btnReportes.addActionListener(this::btnReportesActionPerformed);

        btnSalir.setText("Cerrar sesión");
        btnSalir.addActionListener(this::btnSalirActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1)
                    .addComponent(btnEmpleados, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    .addComponent(btnFacturacion, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    .addComponent(btnCanchas, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    .addComponent(btnJugadores, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    .addComponent(btnServicios, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    .addComponent(btnPaquetes, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    .addComponent(btnReservas, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    .addComponent(btnAgenda, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    .addComponent(btnReportes, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    .addComponent(btnSalir, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    )
                .addGap(40, 40, 40))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(15, 15, 15)
                .addComponent(btnEmpleados, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnFacturacion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnCanchas, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnJugadores, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnPaquetes, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnReservas, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnAgenda, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnReportes, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
new VentanaLogin().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnFacturacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacturacionActionPerformed
        new FrmFacturacion().setVisible(true);
    }//GEN-LAST:event_btnFacturacionActionPerformed

    private void btnEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmpleadosActionPerformed
        new FrmEmpleados().setVisible(true);
    }//GEN-LAST:event_btnEmpleadosActionPerformed

    private void btnCanchasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCanchasActionPerformed
        new FrmCanchas().setVisible(true);
    }//GEN-LAST:event_btnCanchasActionPerformed

    private void btnJugadoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJugadoresActionPerformed
        FrmJugadores ventana = new FrmJugadores();
        ventana.setPermitirConfigurarDescuento(rol.equals("Administrador"));
        ventana.setVisible(true);
    }//GEN-LAST:event_btnJugadoresActionPerformed

    private void btnServiciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnServiciosActionPerformed
        new FrmServicios().setVisible(true);
    }//GEN-LAST:event_btnServiciosActionPerformed

    private void btnPaquetesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPaquetesActionPerformed
        new FrmPaquetes().setVisible(true);
    }//GEN-LAST:event_btnPaquetesActionPerformed

    private void btnReservasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReservasActionPerformed
        new FrmReservas(rol).setVisible(true);
    }//GEN-LAST:event_btnReservasActionPerformed

    private void btnAgendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgendaActionPerformed
        new FrmAgenda().setVisible(true);
    }//GEN-LAST:event_btnAgendaActionPerformed

    private void btnReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportesActionPerformed
        new FrmReportes().setVisible(true);
    }//GEN-LAST:event_btnReportesActionPerformed

    public static void main(String args[]) {
        Sistema.cargarDatosPrueba();
        java.awt.EventQueue.invokeLater(() -> new MenuAdministrador().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgenda;
    private javax.swing.JButton btnCanchas;
    private javax.swing.JButton btnEmpleados;
    private javax.swing.JButton btnFacturacion;
    private javax.swing.JButton btnJugadores;
    private javax.swing.JButton btnPaquetes;
    private javax.swing.JButton btnReportes;
    private javax.swing.JButton btnReservas;
    private javax.swing.JButton btnSalir;
    private javax.swing.JButton btnServicios;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
