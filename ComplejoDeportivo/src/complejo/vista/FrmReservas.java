package complejo.vista;

import complejo.gestion.Sistema;
import complejo.modelo.Cancha;
import complejo.modelo.Cobrable;
import complejo.modelo.Jugador;
import complejo.modelo.Paquete;
import complejo.modelo.Reserva;
import complejo.modelo.Servicio;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * RF05 - Creación de reservas (Recepcionista)
 * RF06 - Estado de la reserva (Recepcionista: confirmar/cancelar, Encargado: iniciar/finalizar)
 */
public class FrmReservas extends javax.swing.JFrame {

    private String rol;

    public FrmReservas(String rol) {
        initComponents();
        this.rol = rol;
        aplicarPermisos();
        cargarCanchas();
        cargarJugadores();
        cargarServiciosYPaquetes();
        txtCantidad.setText("1");
        mostrarReservas();
    }

    private void aplicarPermisos() {
        boolean esEncargado = rol.equals("Encargado de Cancha");
        btnCrear.setVisible(!esEncargado);
        btnConfirmar.setVisible(!esEncargado);
        btnCancelar.setVisible(!esEncargado);
        btnIniciar.setVisible(esEncargado);
        btnFinalizar.setVisible(esEncargado);
        btnIncidencia.setVisible(esEncargado);
    }

    private void cargarCanchas() {
        cboCancha.removeAllItems();
        Cancha[] canchas = Sistema.canchas.getCanchas();
        for (int i = 0; i < Sistema.canchas.getCantidad(); i++) {
            cboCancha.addItem(canchas[i].getCodigo() + " - " + canchas[i].getNombre());
        }
    }

    private void cargarJugadores() {
        DefaultListModel<String> lista = new DefaultListModel<>();
        Jugador[] jugadores = Sistema.jugadores.getJugadores();
        for (int i = 0; i < Sistema.jugadores.getCantidad(); i++) {
            lista.addElement(jugadores[i].getDni() + " - " + jugadores[i].getNombreCompleto());
        }
        lstParticipantes.setModel(lista);
    }

    private void cargarServiciosYPaquetes() {
        DefaultListModel<String> lista = new DefaultListModel<>();
        Servicio[] servicios = Sistema.servicios.getServicios();
        for (int i = 0; i < Sistema.servicios.getCantidadServicios(); i++) {
            lista.addElement(servicios[i].getCodigo() + " - " + servicios[i].getNombre() + " (S/ " + servicios[i].getPrecio() + ")");
        }
        Paquete[] paquetes = Sistema.servicios.getPaquetes();
        for (int i = 0; i < Sistema.servicios.getCantidadPaquetes(); i++) {
            lista.addElement(paquetes[i].getCodigo() + " - " + paquetes[i].getNombre() + " (S/ " + paquetes[i].getPrecio() + ")");
        }
        lstItems.setModel(lista);
    }

    private Cobrable itemEnPosicion(int posicion) {
        int cantidadServicios = Sistema.servicios.getCantidadServicios();
        if (posicion < cantidadServicios) {
            return Sistema.servicios.getServicios()[posicion];
        }
        return Sistema.servicios.getPaquetes()[posicion - cantidadServicios];
    }

    private void mostrarReservas() {
        DefaultTableModel modelo = (DefaultTableModel) tblReservas.getModel();
        modelo.setRowCount(0);

        Reserva[] reservas = Sistema.reservas.getReservas();
        for (int i = 0; i < Sistema.reservas.getCantidad(); i++) {
            Reserva r = reservas[i];
            Object[] fila = {r.getNumero(), r.getCancha().getCodigo(), r.getFechaTexto(), r.getHorario(),
                r.getTitular().getNombreCompleto(), r.getCantidadParticipantes() + 1,
                redondear(r.calcularAlquilerConDescuento()), redondear(r.calcularServicios()),
                redondear(r.getAdelanto()), r.getEstado()};
            modelo.addRow(fila);
        }
    }

    private double redondear(double numero) {
        return Math.round(numero * 100) / 100.0;
    }

    private int numeroSeleccionado() {
        int fila = tblReservas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una reserva de la tabla");
            return -1;
        }
        return Integer.parseInt(tblReservas.getValueAt(fila, 0).toString());
    }

    private void mostrarResultado(String resultado, String mensajeOk) {
        if (resultado.equals("OK")) {
            JOptionPane.showMessageDialog(this, mensajeOk);
            mostrarReservas();
        } else {
            JOptionPane.showMessageDialog(this, resultado);
        }
    }

    private void limpiar() {
        txtDni.setText("");
        txtFecha.setText("");
        txtCantidad.setText("1");
        lstItems.clearSelection();
        cboHora.setSelectedIndex(0);
        cboDuracion.setSelectedIndex(0);
        lstParticipantes.clearSelection();
        tblReservas.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDni = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        lblCancha = new javax.swing.JLabel();
        cboCancha = new javax.swing.JComboBox<>();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblHora = new javax.swing.JLabel();
        cboHora = new javax.swing.JComboBox<>();
        lblDuracion = new javax.swing.JLabel();
        cboDuracion = new javax.swing.JComboBox<>();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        lblParticipantes = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        lstParticipantes = new javax.swing.JList<>();
        lblItems = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        lstItems = new javax.swing.JList<>();
        btnCrear = new javax.swing.JButton();
        btnConfirmar = new javax.swing.JButton();
        btnIniciar = new javax.swing.JButton();
        btnFinalizar = new javax.swing.JButton();
        btnIncidencia = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnHistorial = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReservas = new javax.swing.JTable();
        lblInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Reservas");

        lblDni.setText("DNI del titular:");

        lblCancha.setText("Cancha:");

        lblFecha.setText("Fecha (año/mes/dia):");

        lblHora.setText("Hora de inicio:");

        cboHora.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22" }));

        lblDuracion.setText("Duración (horas):");

        cboDuracion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3" }));

        lblCantidad.setText("Cantidad de cada servicio:");

        lblParticipantes.setText("Participantes (Ctrl + clic):");

        jScrollPane2.setViewportView(lstParticipantes);

        lblItems.setText("Servicios y paquetes (Ctrl + clic):");

        jScrollPane3.setViewportView(lstItems);

        btnCrear.setText("Crear reserva");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });

        btnConfirmar.setText("Confirmar (adelanto 50%)");
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });

        btnIniciar.setText("Iniciar partido");
        btnIniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarActionPerformed(evt);
            }
        });

        btnFinalizar.setText("Finalizar partido");
        btnFinalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarActionPerformed(evt);
            }
        });

        btnIncidencia.setText("Registrar incidencia");
        btnIncidencia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIncidenciaActionPerformed(evt);
            }
        });

        btnCancelar.setText("Cancelar reserva");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        btnHistorial.setText("Ver historial");
        btnHistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHistorialActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        tblReservas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "Cancha", "Fecha", "Horario", "Titular", "Personas", "Alquiler (S/)", "Servicios (S/)", "Adelanto (S/)", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblReservas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblReservasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblReservas);

        lblInfo.setText("Selecciona una reserva de la tabla para confirmarla, iniciarla, finalizarla, cancelarla o ver su historial.");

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
                            .addComponent(lblFecha)
                            .addComponent(lblDuracion)
                            .addComponent(lblParticipantes))
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cboDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCancha)
                            .addComponent(lblHora)
                            .addComponent(lblCantidad)
                            .addComponent(lblItems))
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cboCancha, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cboHora, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnCrear)
                        .addGap(12, 12, 12)
                        .addComponent(btnConfirmar)
                        .addGap(12, 12, 12)
                        .addComponent(btnIniciar)
                        .addGap(12, 12, 12)
                        .addComponent(btnFinalizar)
                        .addGap(12, 12, 12)
                        .addComponent(btnIncidencia)
                        .addGap(12, 12, 12)
                        .addComponent(btnCancelar)
                        .addGap(12, 12, 12)
                        .addComponent(btnHistorial)
                        .addGap(12, 12, 12)
                        .addComponent(btnLimpiar))
                    .addComponent(jScrollPane1)
                    .addComponent(lblInfo))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDni)
                    .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCancha)
                    .addComponent(cboCancha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFecha)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHora)
                    .addComponent(cboHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDuracion)
                    .addComponent(cboDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCantidad)
                    .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblParticipantes)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblItems)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCrear)
                    .addComponent(btnConfirmar)
                    .addComponent(btnIniciar)
                    .addComponent(btnFinalizar)
                    .addComponent(btnIncidencia)
                    .addComponent(btnCancelar)
                    .addComponent(btnHistorial)
                    .addComponent(btnLimpiar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(lblInfo)
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        try {
            Jugador titular = Sistema.jugadores.buscar(txtDni.getText().trim());

            Cancha cancha = Sistema.canchas.getCanchas()[cboCancha.getSelectedIndex()];

            int fecha = Integer.parseInt(txtFecha.getText().trim());
            int hora = Integer.parseInt(cboHora.getSelectedItem().toString());
            int duracion = Integer.parseInt(cboDuracion.getSelectedItem().toString());

            int[] posiciones = lstParticipantes.getSelectedIndices();
            Jugador[] participantes = new Jugador[posiciones.length];
            int cantidadParticipantes = 0;
            for (int i = 0; i < posiciones.length; i++) {
                Jugador j = Sistema.jugadores.getJugadores()[posiciones[i]];
                if (j != titular) {
                    participantes[cantidadParticipantes] = j;
                    cantidadParticipantes++;
                }
            }

            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            int[] elegidos = lstItems.getSelectedIndices();
            Cobrable[] items = new Cobrable[elegidos.length];
            int[] cantidades = new int[elegidos.length];
            for (int i = 0; i < elegidos.length; i++) {
                items[i] = itemEnPosicion(elegidos[i]);
                cantidades[i] = cantidad;
            }

            String resultado = Sistema.reservas.crear(titular, cancha, fecha, hora, duracion,
                    participantes, cantidadParticipantes, items, cantidades, elegidos.length,
                    Sistema.usuarioActual);
            if (resultado.equals("OK")) {
                JOptionPane.showMessageDialog(this, "Reserva registrada (Pendiente)");
                mostrarReservas();
                cargarServiciosYPaquetes();
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, resultado);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La fecha (aaaammdd) y la cantidad deben ser números");
        }
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        int numero = numeroSeleccionado();
        if (numero == -1) {
            return;
        }
        String resultado = Sistema.reservas.confirmar(numero);
        Reserva r = Sistema.reservas.buscar(numero);
        mostrarResultado(resultado, "Reserva confirmada. Adelanto (50%): S/ " + redondear(r.getAdelanto()));
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarActionPerformed
        int numero = numeroSeleccionado();
        if (numero == -1) {
            return;
        }
        mostrarResultado(Sistema.reservas.iniciar(numero, Sistema.usuarioActual),
                "Partido iniciado: la reserva está En Juego y la cancha Ocupada");
    }//GEN-LAST:event_btnIniciarActionPerformed

    private void btnFinalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarActionPerformed
        int numero = numeroSeleccionado();
        if (numero == -1) {
            return;
        }
        mostrarResultado(Sistema.reservas.finalizar(numero, Sistema.usuarioActual),
                "Partido finalizado: la cancha vuelve a estar Disponible");
    }//GEN-LAST:event_btnFinalizarActionPerformed

    private void btnIncidenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIncidenciaActionPerformed
        int numero = numeroSeleccionado();
        if (numero == -1) {
            return;
        }
        String descripcion = JOptionPane.showInputDialog(this, "Describe la incidencia (ej. red rota):");
        if (descripcion == null) {
            return;
        }
        String texto = JOptionPane.showInputDialog(this, "Cargo por la incidencia (S/):");
        if (texto == null) {
            return;
        }
        try {
            double monto = Double.parseDouble(texto.trim());
            mostrarResultado(Sistema.reservas.registrarIncidencia(numero, descripcion.trim(), monto, Sistema.usuarioActual),
                    "Incidencia registrada. Se cobrará en el comprobante.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingresa un monto válido");
        }
    }//GEN-LAST:event_btnIncidenciaActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        int numero = numeroSeleccionado();
        if (numero == -1) {
            return;
        }
        String texto = JOptionPane.showInputDialog(this, "¿Con cuántas horas de anticipación se cancela?");
        if (texto == null) {
            return;
        }
        try {
            int horas = Integer.parseInt(texto.trim());
            String mensaje;
            if (horas >= 24) {
                mensaje = "Reserva cancelada. Se devuelve el adelanto.";
            } else {
                mensaje = "Reserva cancelada. El adelanto queda retenido (menos de 24 h).";
            }
            mostrarResultado(Sistema.reservas.cancelar(numero, horas), mensaje);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingresa un número de horas válido");
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialActionPerformed
        int numero = numeroSeleccionado();
        if (numero == -1) {
            return;
        }
        Reserva r = Sistema.reservas.buscar(numero);
        JOptionPane.showMessageDialog(this, r.getHistorialTexto());
    }//GEN-LAST:event_btnHistorialActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tblReservasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblReservasMouseClicked
    }//GEN-LAST:event_tblReservasMouseClicked

    public static void main(String args[]) {
        Sistema.cargarDatosPrueba();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmReservas("Recepcionista").setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnFinalizar;
    private javax.swing.JButton btnHistorial;
    private javax.swing.JButton btnIncidencia;
    private javax.swing.JButton btnIniciar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JComboBox<String> cboCancha;
    private javax.swing.JComboBox<String> cboDuracion;
    private javax.swing.JComboBox<String> cboHora;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblCancha;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblDuracion;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblHora;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblItems;
    private javax.swing.JLabel lblParticipantes;
    private javax.swing.JList<String> lstItems;
    private javax.swing.JList<String> lstParticipantes;
    private javax.swing.JTable tblReservas;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtFecha;
    // End of variables declaration//GEN-END:variables
}
