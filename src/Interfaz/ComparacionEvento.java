/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 1: Registro de Eventos Deportivos
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
//-----------------------------------------------------------------------------------
package Interfaz;
//---------------------------------------------------------------------------------------------------
//LIBRERIAS NECESARIAS
import java.util.LinkedList;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ComparacionEvento extends javax.swing.JFrame {
     private JTable tabla;
    private LinkedList<Evento> listaEventos;
    private DefaultTableModel modeloTabla;//modelo de la tabla

    public ComparacionEvento(LinkedList<Evento> listaEventos) {
        
        this.listaEventos = listaEventos;
        initComponents();
        
        //---------------------------------------------------------------------------------------------------
        //ANADIR JTABLE POR CODIGO
        JScrollPane scrollPane = crearTablaEventos();

        //TAMANO DEL JTABLE DE DATOS
        scrollPane.setBounds(15, 50, 600, 425);
        
        jPanel1.add(scrollPane);

        
        //---------------------------------------------------------------------------------------------------
        //CARGAR LOS COMBOBOX CON LAS HORAS
        for (int i = 0; i < 24; i++) {//menos de 24h al dia 
            for (int j = 0; j < 60; j += 30) {
                HoraInicioCombobox.addItem(String.format("%02d:%02d", i, j));
                  HoraFinCombobox.addItem(String.format("%02d:%02d", i, j));
            }
        }
        //---------------------------------------------------------------------------------------------------
    }
    


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        BuscarButton = new javax.swing.JButton();
        HoraInicioCombobox = new javax.swing.JComboBox<>();
        HoraFinCombobox = new javax.swing.JComboBox<>();
        SalirButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 255, 102));

        jLabel3.setText("Hora inicio:");

        jLabel4.setText("Hora fin:");

        BuscarButton.setBackground(new java.awt.Color(0, 204, 204));
        BuscarButton.setText("Buscar");
        BuscarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BuscarButtonActionPerformed(evt);
            }
        });

        HoraInicioCombobox.setSelectedIndex(-1);
        HoraInicioCombobox.setSelectedItem(null);

        HoraFinCombobox.setSelectedIndex(-1);
        HoraFinCombobox.setSelectedItem(null);

        SalirButton.setBackground(new java.awt.Color(255, 102, 102));
        SalirButton.setText("Salir");
        SalirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jLabel3)
                        .addGap(39, 39, 39)
                        .addComponent(HoraInicioCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(111, 111, 111)
                        .addComponent(jLabel4)
                        .addGap(27, 27, 27)
                        .addComponent(HoraFinCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 241, Short.MAX_VALUE)
                        .addComponent(BuscarButton))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(SalirButton)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(BuscarButton)
                    .addComponent(HoraInicioCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(HoraFinCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 410, Short.MAX_VALUE)
                .addComponent(SalirButton)
                .addGap(28, 28, 28))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SalirButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirButtonActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_SalirButtonActionPerformed

    private void BuscarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BuscarButtonActionPerformed
        buscarEventos();//llamado del metodo 
    }//GEN-LAST:event_BuscarButtonActionPerformed

  
   //---------------------------------------------------------------------------------------------------
    //CREACION JTABLE 
    private JScrollPane crearTablaEventos() {
        String[] columnas = {"ID del evento", "Año", "Mes", "Día", "Hora", "Deporte", 
            "Competición", "País", "Equipo A", "Equipo B"};//anade sus titulos
        
        modeloTabla = new DefaultTableModel(columnas, 0);//modelo de la tabla
        tabla = new JTable (modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tabla);
        return scrollPane;
    }
    //---------------------------------------------------------------------------------------------------
    //BOTON BUSCAR
    private void buscarEventos() {
        // Obtener las horas de inicio y fin de la búsqueda
        String horaInicioStr = (String) HoraInicioCombobox.getSelectedItem();
        String horaFinStr = (String) HoraFinCombobox.getSelectedItem();

        // Realizar la búsqueda recursiva
        LinkedList<Evento> eventosEncontrados = buscarEventosRecursivo(listaEventos, horaInicioStr, horaFinStr);

        // Mostrara los eventos encontrados en la tabla
        mostrarEventosEncontrados(eventosEncontrados);
    }
    //---------------------------------------------------------------------------------------------------
    private LinkedList<Evento> buscarEventosRecursivo(LinkedList<Evento> eventos, String horaInicio, String horaFin) {
        LinkedList<Evento> eventosEncontrados = new LinkedList<>();
        
        
        // Realizar búsqueda recursiva
        buscarEventosRecursivoHelper(eventos, horaInicio, horaFin, eventosEncontrados, 0);//SE LLAMA AL METODO 
        return eventosEncontrados;//devuelve la lista con los eventos encontrados
    }
    //---------------------------------------------------------------------------------------------------
    //MUESTRA EL EVENTO EN EL TABLE
     private void mostrarEventosEncontrados(LinkedList<Evento> eventosEncontrados) {
        // Limpiar tabla
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        model.setRowCount(0);

        // Mostrar los eventos encontrados en la tabla
        for (Evento evento : eventosEncontrados) {
            Object[] rowData = {
                    evento.getId(),
                    evento.getAnio(),
                    evento.getMes(),
                    evento.getDia(),
                    evento.getHora(),
                    evento.getDeporte(),
                    evento.getNombre(),
                    evento.getPais(),
                    evento.getEquipoA(),
                    evento.getEquipoB()
            };
            model.addRow(rowData);
        }
    }
     //---------------------------------------------------------------------------------------------------
     private void buscarEventosRecursivoHelper(LinkedList<Evento> eventos, String horaInicio, String horaFin, LinkedList<Evento> eventosEncontrados, int index) {
        if (index >= eventos.size()) {
            return;
        }

        Evento eventoActual = eventos.get(index);
        String horaEvento = eventoActual.getHora();

        // Si la hora del evento está dentro del rango, lo anade a la lista de eventos encontrados
        if (horaEvento.compareTo(horaInicio) >= 0 && horaEvento.compareTo(horaFin) <= 0) {
            eventosEncontrados.add(eventoActual);
        }

        // Continuar la búsqueda recursiva con el siguiente evento
        buscarEventosRecursivoHelper(eventos, horaInicio, horaFin, eventosEncontrados, index + 1);
    }
//---------------------------------------------------------------------------------------------------

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BuscarButton;
    private javax.swing.JComboBox<String> HoraFinCombobox;
    private javax.swing.JComboBox<String> HoraInicioCombobox;
    private javax.swing.JButton SalirButton;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
