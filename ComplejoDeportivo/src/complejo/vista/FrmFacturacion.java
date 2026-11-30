package complejo.vista;

import complejo.gestion.Sistema;
import complejo.modelo.Boleta;
import complejo.modelo.Comprobante;
import complejo.modelo.Factura;
import complejo.modelo.Reserva;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * RF07 - Facturación automática al cierre de la reserva
 */
public class FrmFacturacion extends javax.swing.JFrame {

    private Reserva[] pendientes = new Reserva[500];

    public FrmFacturacion() {
        initComponents();
        txtIncidencias.setText("0");
        cargarReservasPendientes();
        mostrarComprobantes();
    }

    private void cargarReservasPendientes() {
        cboReserva.removeAllItems();
        int cantidadPendientes = 0;
        Reserva[] reservas = Sistema.reservas.getReservas();
        for (int i = 0; i < Sistema.reservas.getCantidad(); i++) {
            Reserva r = reservas[i];
            if (r.getEstado().equals("Finalizada") && !Sistema.comprobantes.yaFacturada(r.getNumero())) {
                pendientes[cantidadPendientes] = r;
                cantidadPendientes++;
                cboReserva.addItem(r.getNumero() + " - " + r.getTitular().getNombreCompleto() + " - " + r.getFechaTexto());
            }
        }
    }

    private void mostrarComprobantes() {
        DefaultTableModel modelo = (DefaultTableModel) tblComprobantes.getModel();
        modelo.setRowCount(0);
        Comprobante[] lista = Sistema.comprobantes.getComprobantes();
        for (int i = 0; i < Sistema.comprobantes.getCantidad(); i++) {
            Comprobante c = lista[i];
            Object[] fila = {c.getNumero(), c.getTipo(), c.getReserva().getNumero(),
                c.getReserva().getTitular().getNombreCompleto(), redondear(c.getSubtotal()), redondear(c.getIgv()),
                redondear(c.getTotal()), redondear(c.getAdelanto()), redondear(c.getSaldo())};
            modelo.addRow(fila);
        }
    }

    private double redondear(double numero) {
        return Math.round(numero * 100) / 100.0;
    }

    private void limpiar() {
        txtIncidencias.setText("0");
        txtRuc.setText("");
        txtRazon.setText("");
        cboTipo.setSelectedIndex(0);
        tblComprobantes.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblReserva = new javax.swing.JLabel();
        cboReserva = new javax.swing.JComboBox<>();
        lblTipo = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        lblIncidencias = new javax.swing.JLabel();
        txtIncidencias = new javax.swing.JTextField();
        lblRuc = new javax.swing.JLabel();
        txtRuc = new javax.swing.JTextField();
        lblRazon = new javax.swing.JLabel();
        txtRazon = new javax.swing.JTextField();
        btnEmitir = new javax.swing.JButton();
        btnDetalle = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblComprobantes = new javax.swing.JTable();
        lblInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Facturación");

        lblReserva.setText("Reserva finalizada:");

        cboReserva.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        lblTipo.setText("Tipo de comprobante:");

        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Boleta", "Factura" }));

        lblIncidencias.setText("Cargo por incidencias (S/):");

        lblRuc.setText("RUC (solo factura):");

        lblRazon.setText("Razón social (solo factura):");

        btnEmitir.setText("Emitir comprobante");
        btnEmitir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmitirActionPerformed(evt);
            }
        });

        btnDetalle.setText("Ver detalle");
        btnDetalle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDetalleActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        tblComprobantes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "Tipo", "Reserva", "Cliente", "Subtotal (S/)", "IGV (S/)", "Total (S/)", "Adelanto (S/)", "Saldo (S/)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblComprobantes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblComprobantesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblComprobantes);

        lblInfo.setText("Total = alquiler (con descuento) + servicios y paquetes + incidencias + IGV 18%.  Saldo = total - adelanto.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblReserva)
            .addComponent(lblIncidencias)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(cboReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtIncidencias, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(40, 40, 40)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblTipo)
            .addComponent(lblRuc)
            .addComponent(lblRazon)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtRuc, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtRazon, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            )
            .addGroup(layout.createSequentialGroup()
            .addComponent(btnEmitir)
            .addGap(12, 12, 12)
            .addComponent(btnDetalle)
            .addGap(12, 12, 12)
            .addComponent(btnLimpiar)
            )
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 820, Short.MAX_VALUE)
            .addComponent(lblInfo)
            )
            .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblReserva)
            .addComponent(cboReserva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblTipo)
            .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblIncidencias)
            .addComponent(txtIncidencias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblRuc)
            .addComponent(txtRuc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblRazon)
            .addComponent(txtRazon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(18, 18, 18)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(btnEmitir)
            .addComponent(btnDetalle)
            .addComponent(btnLimpiar)
            )
            .addGap(18, 18, 18)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
            .addGap(10, 10, 10)
            .addComponent(lblInfo)
            .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnEmitirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmitirActionPerformed
        if (cboReserva.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "No hay reservas finalizadas pendientes de facturar");
            return;
        }
        try {
            Reserva r = pendientes[cboReserva.getSelectedIndex()];
            double incidencias = Double.parseDouble(txtIncidencias.getText().trim());

            Comprobante c;
            if (cboTipo.getSelectedItem().toString().equals("Factura")) {
                c = new Factura(r, incidencias, txtRuc.getText().trim(), txtRazon.getText().trim());
            } else {
                c = new Boleta(r, incidencias);
            }

            String resultado = Sistema.comprobantes.emitir(c);
            if (resultado.equals("OK")) {
                JOptionPane.showMessageDialog(this, c.getDetalle());
                cargarReservasPendientes();
                mostrarComprobantes();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, resultado);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El cargo por incidencias debe ser un número");
        }
    }//GEN-LAST:event_btnEmitirActionPerformed

    private void btnDetalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetalleActionPerformed
        int fila = tblComprobantes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un comprobante de la tabla");
            return;
        }
        int numero = Integer.parseInt(tblComprobantes.getValueAt(fila, 0).toString());
        JOptionPane.showMessageDialog(this, Sistema.comprobantes.buscar(numero).getDetalle());
    }//GEN-LAST:event_btnDetalleActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tblComprobantesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblComprobantesMouseClicked
    }//GEN-LAST:event_tblComprobantesMouseClicked

    public static void main(String args[]) {
        Sistema.cargarDatosPrueba();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmFacturacion().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDetalle;
    private javax.swing.JButton btnEmitir;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JComboBox<String> cboReserva;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblIncidencias;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblRazon;
    private javax.swing.JLabel lblReserva;
    private javax.swing.JLabel lblRuc;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JTable tblComprobantes;
    private javax.swing.JTextField txtIncidencias;
    private javax.swing.JTextField txtRazon;
    private javax.swing.JTextField txtRuc;
    // End of variables declaration//GEN-END:variables
}
