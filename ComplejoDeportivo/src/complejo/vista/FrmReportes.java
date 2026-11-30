package complejo.vista;

import complejo.gestion.Reportes;
import complejo.gestion.Sistema;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * RF08 - Reportes gerenciales (solo Administrador)
 */
public class FrmReportes extends javax.swing.JFrame {

    public FrmReportes() {
        initComponents();
    }

    private void generar() {
        String[] columnas;
        Object[][] filas;
        int opcion = cboReporte.getSelectedIndex();

        if (opcion == 1) {
            columnas = new String[]{"Empleado", "Rol", "Reservas registradas", "Partidos supervisados"};
            filas = Reportes.productividadPersonal();
        } else if (opcion == 2) {
            columnas = new String[]{"Puesto", "DNI", "Jugador", "Reservas finalizadas", "Tipo"};
            filas = Reportes.topJugadores();
        } else {
            int desde;
            int hasta;
            try {
                desde = Integer.parseInt(txtDesde.getText().trim());
                hasta = Integer.parseInt(txtHasta.getText().trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Escribe las fechas con el formato aaaammdd (ej: 20261130)");
                return;
            }
            if (desde > hasta) {
                JOptionPane.showMessageDialog(this, "La fecha 'desde' no puede ser mayor que 'hasta'");
                return;
            }
            if (opcion == 0) {
                if (desde / 100 != hasta / 100) {
                    JOptionPane.showMessageDialog(this, "Para la ocupación, el rango debe estar dentro del mismo mes");
                    return;
                }
                columnas = new String[]{"Código", "Cancha", "Horas reservadas", "Horas disponibles", "% Ocupación"};
                filas = Reportes.ocupacionPorCancha(desde, hasta);
            } else {
                columnas = new String[]{"N° reserva", "Fecha", "Cancha", "Alquiler (S/)", "Servicios (S/)", "Paquetes (S/)", "Total (S/)"};
                filas = Reportes.ingresos(desde, hasta);
            }
        }
        tblReporte.setModel(new DefaultTableModel(filas, columnas));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblReporte = new javax.swing.JLabel();
        cboReporte = new javax.swing.JComboBox<>();
        lblDesde = new javax.swing.JLabel();
        txtDesde = new javax.swing.JTextField();
        lblHasta = new javax.swing.JLabel();
        txtHasta = new javax.swing.JTextField();
        btnGenerar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReporte = new javax.swing.JTable();
        lblInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Reportes gerenciales");

        lblReporte.setText("Reporte:");

        cboReporte.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ocupación por cancha", "Productividad del personal", "Jugadores con más reservas", "Ingresos por rango de fechas" }));

        lblDesde.setText("Desde (aaaammdd):");

        lblHasta.setText("Hasta (aaaammdd):");

        btnGenerar.setText("Generar reporte");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });

        tblReporte.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Resultado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblReporte.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblReporteMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblReporte);

        lblInfo.setText("Los reportes se calculan recorriendo los arreglos de objetos del sistema.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblReporte)
            .addComponent(lblDesde)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(cboReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(txtDesde, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(40, 40, 40)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHasta)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtHasta, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            )
            .addGroup(layout.createSequentialGroup()
            .addComponent(btnGenerar)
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
            .addComponent(lblReporte)
            .addComponent(cboReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblDesde)
            .addComponent(txtDesde, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblHasta)
            .addComponent(txtHasta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(18, 18, 18)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(btnGenerar)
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

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        generar();
    }//GEN-LAST:event_btnGenerarActionPerformed

    private void tblReporteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblReporteMouseClicked
    }//GEN-LAST:event_tblReporteMouseClicked

    public static void main(String args[]) {
        Sistema.cargarDatosPrueba();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmReportes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGenerar;
    private javax.swing.JComboBox<String> cboReporte;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDesde;
    private javax.swing.JLabel lblHasta;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblReporte;
    private javax.swing.JTable tblReporte;
    private javax.swing.JTextField txtDesde;
    private javax.swing.JTextField txtHasta;
    // End of variables declaration//GEN-END:variables
}
