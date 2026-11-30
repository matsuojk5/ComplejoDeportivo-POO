package complejo.vista;

import complejo.gestion.Sistema;
import complejo.modelo.Frecuente;
import complejo.modelo.Jugador;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * RF03 - Gestión de Jugadores (Recepcionista)
 * El botón "Configurar descuento" es solo para el Administrador.
 */
public class FrmJugadores extends javax.swing.JFrame {

    public FrmJugadores() {
        initComponents();
        mostrarJugadores();
    }

    public void setPermitirConfigurarDescuento(boolean permitir) {
        btnDescuento.setVisible(permitir);
    }

    private void mostrarJugadores() {
        DefaultTableModel modelo = (DefaultTableModel) tblJugadores.getModel();
        modelo.setRowCount(0);

        Jugador[] jugadores = Sistema.jugadores.getJugadores();
        for (int i = 0; i < Sistema.jugadores.getCantidad(); i++) {
            Jugador j = jugadores[i];
            Object[] fila = {j.getDni(), j.getNombres(), j.getApellidos(), j.getTelefono(),
                             j.getCorreo(), j.getReservasFinalizadas(), j.getTipoNombre()};
            modelo.addRow(fila);
        }
        lblInfo.setText("Un jugador pasa a Frecuente con 5 reservas finalizadas   |   Descuento actual del Frecuente: "
                + Frecuente.getPorcentaje() + "%");
    }

    private void limpiar() {
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDni.setEditable(true);
        tblJugadores.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDni = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        lblNombres = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblApellidos = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnDescuento = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblJugadores = new javax.swing.JTable();
        lblInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Jugadores");

        lblDni.setText("DNI:");

        lblNombres.setText("Nombres:");

        lblTelefono.setText("Teléfono:");

        lblApellidos.setText("Apellidos:");

        lblCorreo.setText("Correo:");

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

        btnDescuento.setText("Configurar descuento");
        btnDescuento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescuentoActionPerformed(evt);
            }
        });

        tblJugadores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombres", "Apellidos", "Teléfono", "Correo", "Reservas finalizadas", "Tipo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblJugadores.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblJugadoresMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblJugadores);

        lblInfo.setText("Un jugador pasa a Frecuente con 5 reservas finalizadas");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblDni)
            .addComponent(lblTelefono)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(40, 40, 40)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblNombres)
            .addComponent(lblApellidos)
            .addComponent(lblCorreo)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            .addGap(12, 12, 12)
            .addComponent(btnDescuento)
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
            .addComponent(lblDni)
            .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblNombres)
            .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblTelefono)
            .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblApellidos)
            .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblCorreo)
            .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(18, 18, 18)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(btnRegistrar)
            .addComponent(btnModificar)
            .addComponent(btnEliminar)
            .addComponent(btnLimpiar)
            .addComponent(btnDescuento)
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
        String dni = txtDni.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();

        Jugador j = new Jugador(dni, nombres, apellidos, telefono, correo);
        String resultado = Sistema.jugadores.registrar(j);
        if (resultado.equals("OK")) {
            JOptionPane.showMessageDialog(this, "Jugador registrado correctamente");
            mostrarJugadores();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, resultado);
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        String resultado = Sistema.jugadores.modificar(txtDni.getText().trim(),
                txtNombres.getText().trim(), txtApellidos.getText().trim(),
                txtTelefono.getText().trim(), txtCorreo.getText().trim());
        if (resultado.equals("OK")) {
            JOptionPane.showMessageDialog(this, "Jugador modificado correctamente");
            mostrarJugadores();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, resultado);
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        String dni = txtDni.getText().trim();
        if (dni.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un jugador de la tabla");
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar al jugador con DNI " + dni + "?");
        if (respuesta == JOptionPane.YES_OPTION) {
            String resultado = Sistema.jugadores.eliminar(dni);
            if (resultado.equals("OK")) {
                JOptionPane.showMessageDialog(this, "Jugador eliminado correctamente");
                mostrarJugadores();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, resultado);
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnDescuentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescuentoActionPerformed
        String texto = JOptionPane.showInputDialog(this,
                "Descuento actual: " + Frecuente.getPorcentaje() + "%\nNuevo descuento (%):");
        if (texto == null) {
            return;
        }
        try {
            double nuevo = Double.parseDouble(texto.trim());
            String resultado = Frecuente.setPorcentaje(nuevo);
            if (resultado.equals("OK")) {
                JOptionPane.showMessageDialog(this, "Descuento actualizado a " + nuevo + "%");
                mostrarJugadores();
            } else {
                JOptionPane.showMessageDialog(this, resultado);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingresa un número válido");
        }
    }//GEN-LAST:event_btnDescuentoActionPerformed

    private void tblJugadoresMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblJugadoresMouseClicked
        int fila = tblJugadores.getSelectedRow();
        String dni = tblJugadores.getValueAt(fila, 0).toString();
        Jugador j = Sistema.jugadores.buscar(dni);

        txtDni.setText(j.getDni());
        txtNombres.setText(j.getNombres());
        txtApellidos.setText(j.getApellidos());
        txtTelefono.setText(j.getTelefono());
        txtCorreo.setText(j.getCorreo());
        txtDni.setEditable(false);
    }//GEN-LAST:event_tblJugadoresMouseClicked

    public static void main(String args[]) {
        Sistema.cargarDatosPrueba();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmJugadores().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDescuento;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JTable tblJugadores;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
