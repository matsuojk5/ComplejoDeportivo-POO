package complejo.vista;

import complejo.gestion.Sistema;
import complejo.modelo.Cancha;
import complejo.modelo.CanchaF11;
import complejo.modelo.CanchaF5;
import complejo.modelo.CanchaF7;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * RF02 - Gestión de Canchas (solo Administrador)
 */
public class FrmCanchas extends javax.swing.JFrame {

    public FrmCanchas() {
        initComponents();
        mostrarCanchas();
    }

    private void mostrarCanchas() {
        DefaultTableModel modelo = (DefaultTableModel) tblCanchas.getModel();
        modelo.setRowCount(0);

        Cancha[] canchas = Sistema.canchas.getCanchas();
        for (int i = 0; i < Sistema.canchas.getCantidad(); i++) {
            Cancha c = canchas[i];
            double tarifaDia = redondear(c.calcularTarifa(12));
            double tarifaNoche = redondear(c.calcularTarifa(20));
            Object[] fila = {c.getCodigo(), c.getNombre(), c.getTipo(), c.getCapacidad(),
                             tarifaDia, tarifaNoche, c.getEstado()};
            modelo.addRow(fila);
        }
    }

    private double redondear(double numero) {
        return Math.round(numero * 100) / 100.0;
    }

    private void limpiar() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtCapacidad.setText("");
        txtTarifa.setText("");
        cboTipo.setSelectedIndex(0);
        cboEstado.setSelectedIndex(0);
        txtCodigo.setEditable(true);
        cboTipo.setEnabled(true);
        tblCanchas.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblTipo = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        lblCapacidad = new javax.swing.JLabel();
        txtCapacidad = new javax.swing.JTextField();
        lblTarifa = new javax.swing.JLabel();
        txtTarifa = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        cboEstado = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCanchas = new javax.swing.JTable();
        lblInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Canchas");

        lblCodigo.setText("Código:");

        lblNombre.setText("Nombre:");

        lblTipo.setText("Tipo:");

        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Fútbol 5", "Fútbol 7", "Fútbol 11" }));

        lblCapacidad.setText("Capacidad:");

        lblTarifa.setText("Tarifa por hora:");

        lblEstado.setText("Estado:");

        cboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Disponible", "Ocupada", "En Mantenimiento" }));

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        tblCanchas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Tipo", "Capacidad", "Tarifa día", "Tarifa noche", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblCanchas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCanchasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblCanchas);

        lblInfo.setText("Recargo nocturno desde las 18:00:  Fútbol 5 = 10%   |   Fútbol 7 = 15%   |   Fútbol 11 = 20%");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblCodigo)
            .addComponent(lblTipo)
            .addComponent(lblTarifa)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtTarifa, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(40, 40, 40)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblNombre)
            .addComponent(lblCapacidad)
            .addComponent(lblEstado)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtCapacidad, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            )
            .addGroup(layout.createSequentialGroup()
            .addComponent(btnRegistrar)
            .addGap(12, 12, 12)
            .addComponent(btnModificar)
            .addGap(12, 12, 12)
            .addComponent(btnEliminar)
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
            .addComponent(lblCodigo)
            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblNombre)
            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblTipo)
            .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblCapacidad)
            .addComponent(txtCapacidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblTarifa)
            .addComponent(txtTarifa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblEstado)
            .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(18, 18, 18)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(btnRegistrar)
            .addComponent(btnModificar)
            .addComponent(btnEliminar)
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

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
            double tarifa = Double.parseDouble(txtTarifa.getText().trim());
            String tipo = cboTipo.getSelectedItem().toString();

            Cancha c;
            if (tipo.equals("Fútbol 5")) {
                c = new CanchaF5(codigo, nombre, capacidad, tarifa);
            } else if (tipo.equals("Fútbol 7")) {
                c = new CanchaF7(codigo, nombre, capacidad, tarifa);
            } else {
                c = new CanchaF11(codigo, nombre, capacidad, tarifa);
            }
            c.setEstado(cboEstado.getSelectedItem().toString());

            String resultado = Sistema.canchas.registrar(c);
            if (resultado.equals("OK")) {
                JOptionPane.showMessageDialog(this, "Cancha registrada correctamente");
                mostrarCanchas();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, resultado);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La capacidad y la tarifa deben ser números");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
            double tarifa = Double.parseDouble(txtTarifa.getText().trim());
            String estado = cboEstado.getSelectedItem().toString();

            String resultado = Sistema.canchas.modificar(codigo, nombre, capacidad, tarifa, estado);
            if (resultado.equals("OK")) {
                JOptionPane.showMessageDialog(this, "Cancha modificada correctamente");
                mostrarCanchas();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, resultado);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La capacidad y la tarifa deben ser números");
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona una cancha de la tabla");
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar la cancha " + codigo + "?");
        if (respuesta == JOptionPane.YES_OPTION) {
            String resultado = Sistema.canchas.eliminar(codigo);
            if (resultado.equals("OK")) {
                JOptionPane.showMessageDialog(this, "Cancha eliminada correctamente");
                mostrarCanchas();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, resultado);
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tblCanchasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCanchasMouseClicked
        int fila = tblCanchas.getSelectedRow();
        String codigo = tblCanchas.getValueAt(fila, 0).toString();
        Cancha c = Sistema.canchas.buscar(codigo);

        txtCodigo.setText(c.getCodigo());
        txtNombre.setText(c.getNombre());
        cboTipo.setSelectedItem(c.getTipo());
        txtCapacidad.setText(String.valueOf(c.getCapacidad()));
        txtTarifa.setText(String.valueOf(c.getTarifaBase()));
        cboEstado.setSelectedItem(c.getEstado());

        txtCodigo.setEditable(false);
        cboTipo.setEnabled(false);
    }//GEN-LAST:event_tblCanchasMouseClicked

    public static void main(String args[]) {
        Sistema.cargarDatosPrueba();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmCanchas().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCapacidad;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTarifa;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JTable tblCanchas;
    private javax.swing.JTextField txtCapacidad;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTarifa;
    // End of variables declaration//GEN-END:variables
}
