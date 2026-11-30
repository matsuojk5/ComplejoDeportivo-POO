package complejo.vista;

import complejo.gestion.Sistema;
import complejo.modelo.Paquete;
import complejo.modelo.Servicio;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * RF04 - Paquetes promocionales (solo Administrador)
 */
public class FrmPaquetes extends javax.swing.JFrame {

    public FrmPaquetes() {
        initComponents();
        mostrarListaServicios();
        mostrarPaquetes();
    }

    private void mostrarListaServicios() {
        DefaultListModel<String> lista = new DefaultListModel<>();
        Servicio[] servicios = Sistema.servicios.getServicios();
        for (int i = 0; i < Sistema.servicios.getCantidadServicios(); i++) {
            lista.addElement(servicios[i].getCodigo() + " - " + servicios[i].getNombre());
        }
        lstServicios.setModel(lista);
    }

    private void mostrarPaquetes() {
        DefaultTableModel modelo = (DefaultTableModel) tblPaquetes.getModel();
        modelo.setRowCount(0);

        Paquete[] paquetes = Sistema.servicios.getPaquetes();
        for (int i = 0; i < Sistema.servicios.getCantidadPaquetes(); i++) {
            Paquete p = paquetes[i];

            double porSeparado = 0;
            for (int k = 0; k < p.getCantidadServicios(); k++) {
                porSeparado = porSeparado + p.getServicios()[k].getPrecio();
            }
            Object[] fila = {p.getCodigo(), p.getNombre(), p.getListaServicios(), p.getPrecio(), porSeparado};
            modelo.addRow(fila);
        }
    }

    private Servicio[] serviciosElegidos() {
        int[] posiciones = lstServicios.getSelectedIndices();
        Servicio[] elegidos = new Servicio[posiciones.length];
        for (int i = 0; i < posiciones.length; i++) {
            elegidos[i] = Sistema.servicios.getServicios()[posiciones[i]];
        }
        return elegidos;
    }

    private void limpiar() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtCodigo.setEditable(true);
        lstServicios.clearSelection();
        tblPaquetes.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblServicios = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        lstServicios = new javax.swing.JList<>();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPaquetes = new javax.swing.JTable();
        lblInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Paquetes Promocionales");

        lblCodigo.setText("Código:");

        lblServicios.setText("Servicios (Ctrl + clic):");

        jScrollPane2.setViewportView(lstServicios);

        lblNombre.setText("Nombre:");

        lblPrecio.setText("Precio promocional:");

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

        tblPaquetes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Servicios incluidos", "Precio promocional", "Precio por separado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPaquetes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPaquetesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblPaquetes);

        lblInfo.setText("El precio del paquete es promocional y cerrado: no se calcula sumando sus servicios.");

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
            .addComponent(lblNombre)
            .addComponent(lblPrecio)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(40, 40, 40)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblServicios)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblCodigo)
            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblServicios)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblNombre)
            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblPrecio)
            .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            double precio = Double.parseDouble(txtPrecio.getText().trim());

            Paquete p = new Paquete(codigo, nombre, precio);
            Servicio[] elegidos = serviciosElegidos();
            for (int i = 0; i < elegidos.length; i++) {
                p.agregarServicio(elegidos[i]);
            }

            String resultado = Sistema.servicios.registrarPaquete(p);
            if (resultado.equals("OK")) {
                JOptionPane.showMessageDialog(this, "Paquete registrado correctamente");
                mostrarPaquetes();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, resultado);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El precio debe ser un número");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            Servicio[] elegidos = serviciosElegidos();

            String resultado = Sistema.servicios.modificarPaquete(codigo, nombre, precio, elegidos, elegidos.length);
            if (resultado.equals("OK")) {
                JOptionPane.showMessageDialog(this, "Paquete modificado correctamente");
                mostrarPaquetes();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, resultado);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El precio debe ser un número");
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un paquete de la tabla");
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar el paquete " + codigo + "?");
        if (respuesta == JOptionPane.YES_OPTION) {
            String resultado = Sistema.servicios.eliminarPaquete(codigo);
            if (resultado.equals("OK")) {
                JOptionPane.showMessageDialog(this, "Paquete eliminado correctamente");
                mostrarPaquetes();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, resultado);
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tblPaquetesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPaquetesMouseClicked
        int fila = tblPaquetes.getSelectedRow();
        String codigo = tblPaquetes.getValueAt(fila, 0).toString();
        Paquete p = Sistema.servicios.buscarPaquete(codigo);

        txtCodigo.setText(p.getCodigo());
        txtNombre.setText(p.getNombre());
        txtPrecio.setText(String.valueOf(p.getPrecioPromocional()));
        txtCodigo.setEditable(false);

        lstServicios.clearSelection();
        Servicio[] servicios = Sistema.servicios.getServicios();
        for (int i = 0; i < Sistema.servicios.getCantidadServicios(); i++) {
            if (p.incluye(servicios[i].getCodigo())) {
                lstServicios.addSelectionInterval(i, i);
            }
        }
    }//GEN-LAST:event_tblPaquetesMouseClicked

    public static void main(String args[]) {
        Sistema.cargarDatosPrueba();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmPaquetes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblServicios;
    private javax.swing.JList<String> lstServicios;
    private javax.swing.JTable tblPaquetes;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
