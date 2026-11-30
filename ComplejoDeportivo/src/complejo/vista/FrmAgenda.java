package complejo.vista;

import complejo.gestion.Sistema;
import complejo.modelo.Cancha;
import complejo.modelo.Reserva;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * RF11 - Agenda diaria: horarios libres y ocupados de una cancha en una fecha
 */
public class FrmAgenda extends javax.swing.JFrame {

    public FrmAgenda() {
        initComponents();
        Cancha[] canchas = Sistema.canchas.getCanchas();
        for (int i = 0; i < Sistema.canchas.getCantidad(); i++) {
            cboCancha.addItem(canchas[i].getCodigo() + " - " + canchas[i].getNombre());
        }
    }

    private void mostrarAgenda() {
        DefaultTableModel modelo = (DefaultTableModel) tblAgenda.getModel();
        modelo.setRowCount(0);
        try {
            String codigo = Sistema.canchas.getCanchas()[cboCancha.getSelectedIndex()].getCodigo();
            int fecha = Integer.parseInt(txtFecha.getText().trim());

            for (int hora = 8; hora < 23; hora++) {
                Reserva r = Sistema.reservas.reservaEn(codigo, fecha, hora);
                String horario = hora + ":00 - " + (hora + 1) + ":00";
                if (r == null) {
                    modelo.addRow(new Object[]{horario, "Libre", "", "", ""});
                } else {
                    modelo.addRow(new Object[]{horario, "Ocupada", r.getNumero(),
                        r.getTitular().getNombreCompleto(), r.getEstado()});
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La fecha debe tener el formato aaaammdd");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCancha = new javax.swing.JLabel();
        cboCancha = new javax.swing.JComboBox<>();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        btnVer = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAgenda = new javax.swing.JTable();
        lblInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Agenda diaria de canchas");

        lblCancha.setText("Cancha:");

        cboCancha.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        lblFecha.setText("Fecha (aaaammdd):");

        btnVer.setText("Ver agenda");
        btnVer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerActionPerformed(evt);
            }
        });

        tblAgenda.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Hora", "Estado", "N° reserva", "Titular", "Estado de la reserva"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblAgenda.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAgendaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblAgenda);

        lblInfo.setText("Horario de atención: 08:00 a 23:00");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblCancha)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(cboCancha, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(40, 40, 40)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblFecha)
            )
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            )
            .addGroup(layout.createSequentialGroup()
            .addComponent(btnVer)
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
            .addComponent(lblCancha)
            .addComponent(cboCancha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(lblFecha)
            .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            )
            .addGap(18, 18, 18)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(btnVer)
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

    private void btnVerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerActionPerformed
        mostrarAgenda();
    }//GEN-LAST:event_btnVerActionPerformed

    private void tblAgendaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblAgendaMouseClicked
    }//GEN-LAST:event_tblAgendaMouseClicked

    public static void main(String args[]) {
        Sistema.cargarDatosPrueba();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmAgenda().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnVer;
    private javax.swing.JComboBox<String> cboCancha;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCancha;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JTable tblAgenda;
    private javax.swing.JTextField txtFecha;
    // End of variables declaration//GEN-END:variables
}
