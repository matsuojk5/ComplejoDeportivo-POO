package complejo.vista;

import complejo.gestion.Sistema;
import complejo.modelo.Administrador;
import complejo.modelo.Empleado;
import complejo.modelo.EncargadoCancha;
import complejo.modelo.Recepcionista;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * RF01 - Gestión de Personal (solo Administrador)
 */
public class FrmEmpleados extends javax.swing.JFrame {

    public FrmEmpleados() {
        initComponents();
        mostrarEmpleados();
    }

    private void mostrarEmpleados() {
        DefaultTableModel modelo = (DefaultTableModel) tblEmpleados.getModel();
        modelo.setRowCount(0);
        Empleado[] empleados = Sistema.empleados.getEmpleados();
        for (int i = 0; i < Sistema.empleados.getCantidad(); i++) {
            Empleado e = empleados[i];
            Object[] fila = {e.getDni(), e.getNombre(), e.getApellidos(), e.getUsuario(), e.getRol()};
            modelo.addRow(fila);
        }
    }

    private void limpiar() {
        txtDni.setText("");
        txtNombre.setText("");
        txtApellidos.setText("");
        txtUsuario.setText("");
        txtClave.setText("");
        cboRol.setSelectedIndex(0);
        txtDni.setEditable(true);
        txtUsuario.setEditable(true);
        txtClave.setEditable(true);
        cboRol.setEnabled(true);
        tblEmpleados.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDni = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblApellidos = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        lblClave = new javax.swing.JLabel();
        txtClave = new javax.swing.JTextField();
        lblRol = new javax.swing.JLabel();
        cboRol = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEmpleados = new javax.swing.JTable();
        lblInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de Personal");

        lblDni.setText("DNI:");

        lblNombre.setText("Nombre:");

        lblUsuario.setText("Usuario:");

        lblApellidos.setText("Apellidos:");

        lblClave.setText("Contraseña:");

        lblRol.setText("Rol:");

        cboRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador", "Recepcionista", "Encargado de Cancha" }));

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

        tblEmpleados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombre", "Apellidos", "Usuario", "Rol"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblEmpleados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblEmpleadosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblEmpleados);

        lblInfo.setText("No se permiten dos empleados con el mismo DNI ni con el mismo usuario. Al modificar se cambian nombre y apellidos.");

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
            .addComponent(lblUsuario)
            .addComponent(lblClave)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtClave, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(40, 40, 40)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblNombre)
            .addComponent(lblApellidos)
            .addComponent(lblRol)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(cboRol, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            .addComponent(lblDni)
            .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblNombre)
            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblUsuario)
            .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblApellidos)
            .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblClave)
            .addComponent(txtClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblRol)
            .addComponent(cboRol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
        String dni = txtDni.getText().trim();
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String clave = txtClave.getText().trim();

        if (dni.isEmpty() || nombre.isEmpty() || apellidos.isEmpty() || usuario.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios");
            return;
        }

        Empleado e;
        String rol = cboRol.getSelectedItem().toString();
        if (rol.equals("Administrador")) {
            e = new Administrador(dni, nombre, apellidos, usuario, clave);
        } else if (rol.equals("Recepcionista")) {
            e = new Recepcionista(dni, nombre, apellidos, usuario, clave);
        } else {
            e = new EncargadoCancha(dni, nombre, apellidos, usuario, clave);
        }

        String resultado = Sistema.empleados.registrar(e);
        if (resultado.equals("OK")) {
            JOptionPane.showMessageDialog(this, "Empleado registrado correctamente");
            mostrarEmpleados();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, resultado);
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        String dni = txtDni.getText().trim();
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        if (nombre.isEmpty() || apellidos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y apellidos son obligatorios");
            return;
        }
        String resultado = Sistema.empleados.modificar(dni, nombre, apellidos);
        if (resultado.equals("OK")) {
            JOptionPane.showMessageDialog(this, "Empleado modificado correctamente");
            mostrarEmpleados();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, resultado);
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        String dni = txtDni.getText().trim();
        if (dni.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado de la tabla");
            return;
        }
        if (txtUsuario.getText().trim().equals(Sistema.usuarioActual)) {
            JOptionPane.showMessageDialog(this, "No puedes eliminar al usuario con el que iniciaste sesión");
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar al empleado con DNI " + dni + "?");
        if (respuesta == JOptionPane.YES_OPTION) {
            String resultado = Sistema.empleados.eliminar(dni);
            if (resultado.equals("OK")) {
                JOptionPane.showMessageDialog(this, "Empleado eliminado correctamente");
                mostrarEmpleados();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, resultado);
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tblEmpleadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblEmpleadosMouseClicked
        int fila = tblEmpleados.getSelectedRow();
        txtDni.setText(tblEmpleados.getValueAt(fila, 0).toString());
        txtNombre.setText(tblEmpleados.getValueAt(fila, 1).toString());
        txtApellidos.setText(tblEmpleados.getValueAt(fila, 2).toString());
        txtUsuario.setText(tblEmpleados.getValueAt(fila, 3).toString());
        cboRol.setSelectedItem(tblEmpleados.getValueAt(fila, 4).toString());
        txtClave.setText("");

        txtDni.setEditable(false);
        txtUsuario.setEditable(false);
        txtClave.setEditable(false);
        cboRol.setEnabled(false);
    }//GEN-LAST:event_tblEmpleadosMouseClicked

    public static void main(String args[]) {
        Sistema.cargarDatosPrueba();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmEmpleados().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboRol;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblClave;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblRol;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JTable tblEmpleados;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtClave;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
