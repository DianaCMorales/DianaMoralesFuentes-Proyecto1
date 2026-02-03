/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 1: Registro de Eventos Deportivos
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
//-----------------------------------------------------------------------------------
package Interfaz;
//-----------------------------------------------------------------------------------
//LIBRERIAS NECESARIAS
import java.util.LinkedList;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class OrdenamientoEvento extends javax.swing.JFrame {
    private JTable tabla;
    private LinkedList<Evento> listaEventos;
    private DefaultTableModel modeloTabla;//modelo de la tabla

   
    public OrdenamientoEvento(LinkedList<Evento> listaEventos) {
        this.listaEventos = listaEventos;
        initComponents();
        
        
        //---------------------------------------------------------------------------------------------------
        //ANADIR JTABLE POR CODIGO
        JScrollPane scrollPane = crearTablaEventos();

        //TAMANO DEL JTABLE DE DATOS
        scrollPane.setBounds(15, 85, 785, 425);
        
        jPanel1.add(scrollPane);

        
        //---------------------------------------------------------------------------------------------------
    }
    

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        OrdenarButton = new javax.swing.JButton();
        SeleccionCombobox = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        EquipoCombobox = new javax.swing.JComboBox<>();
        SalirButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(201, 244, 73));

        OrdenarButton.setBackground(new java.awt.Color(0, 255, 204));
        OrdenarButton.setText("Ordenar y mostrar");
        OrdenarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OrdenarButtonActionPerformed(evt);
            }
        });

        SeleccionCombobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "QuickSort", "Seleccion" }));
        SeleccionCombobox.setSelectedIndex(-1);
        SeleccionCombobox.setSelectedItem(null);

        jLabel1.setText("Seleccione el tipo de algoritmo de ordenamineto :");

        jLabel2.setText("Seleccione el equipo ");

        EquipoCombobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Equipo A", "Equipo B" }));
        EquipoCombobox.setSelectedIndex(-1);
        EquipoCombobox.setSelectedItem(null);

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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(SeleccionCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel1)))
                .addGap(85, 85, 85)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(EquipoCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(73, 73, 73)
                .addComponent(OrdenarButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(SalirButton)
                .addGap(23, 23, 23))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(SeleccionCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(EquipoCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(OrdenarButton)
                            .addComponent(SalirButton))))
                .addContainerGap(442, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SalirButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirButtonActionPerformed
        this.dispose();
    }//GEN-LAST:event_SalirButtonActionPerformed

    private void OrdenarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OrdenarButtonActionPerformed
        ordenarEventos(listaEventos, (String) EquipoCombobox.getSelectedItem());
    }//GEN-LAST:event_OrdenarButtonActionPerformed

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
    //ORDENAR LOS EVENTOS POR MEDIO DE UN ARRAY
    
    private void ordenarEventos(LinkedList<Evento> eventos, String criterio) {
        String metodoOrdenamiento = (String) SeleccionCombobox.getSelectedItem();
        
        // Copiar los datos de la LinkedList a un arreglo para ordenar
        Evento[] eventosArray = eventos.toArray(new Evento[0]);

        // Ordenar el arreglo usando el método de ordenamiento seleccionado
        if (metodoOrdenamiento.equals("QuickSort")) {
            if (criterio.equals("Equipo A")) {
                quicksortPorEquipoA(eventosArray, 0, eventosArray.length - 1);
                
            } else if (criterio.equals("Equipo B")) {
                quicksortPorEquipoB(eventosArray, 0, eventosArray.length - 1);
            }
        } else if (metodoOrdenamiento.equals("Seleccion")) {
            if (criterio.equals("Equipo A")) {
                ordenarPorEquipoA(eventosArray);
            } else if (criterio.equals("Equipo B")) {
                ordenarPorEquipoB(eventosArray);
            }
        }

        // Mostrar los eventos ordenados en la tabla
        mostrarEventosOrdenados(eventosArray);
    }
    //---------------------------------------------------------------------------------------------------
    //QUICKSORT POR EQUIPO A 
    private void quicksortPorEquipoA(Evento[] eventos, int low, int high) {
        if (low < high) {
            int pi = partitionPorEquipoA(eventos, low, high);
            quicksortPorEquipoA(eventos, low, pi - 1);
            quicksortPorEquipoA(eventos, pi + 1, high);
        }
    }
    
    private int partitionPorEquipoA(Evento[] eventos, int low, int high) {
        Evento pivot = eventos[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (eventos[j].getEquipoA().compareTo(pivot.getEquipoA())> 0) {
                i++;
                Evento temp = eventos[i];
                eventos[i] = eventos[j];
                eventos[j] = temp;
            }
        }
        Evento temp = eventos[i + 1];
        eventos[i + 1] = eventos[high];
        eventos[high] = temp;
        return i + 1;
    }

     //---------------------------------------------------------------------------------------------------
    //QUICKSORT POR EQUIPO B
    private void quicksortPorEquipoB(Evento[] eventos, int low, int high) {
        if (low < high) {
            int pi = partitionPorEquipoB(eventos, low, high);
            quicksortPorEquipoB(eventos, low, pi - 1);
            quicksortPorEquipoB(eventos, pi + 1, high);
        }
    }

    private int partitionPorEquipoB(Evento[] eventos, int low, int high) {
        Evento pivot = eventos[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (eventos[j].getEquipoB().compareTo(pivot.getEquipoB()) > 0) {
                i++;
                Evento temp = eventos[i];
                eventos[i] = eventos[j];
                eventos[j] = temp;
            }
        }
        Evento temp = eventos[i + 1];
        eventos[i + 1] = eventos[high];
        eventos[high] = temp;
        return i + 1;
    }
     //---------------------------------------------------------------------------------------------------
    //SELECCION EQUIPO A 
    private void ordenarPorEquipoA(Evento[] eventos) {
        for (int i = 0; i < eventos.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < eventos.length; j++) {
                if (eventos[j].getEquipoA().compareTo(eventos[maxIndex].getEquipoA()) > 0) {
                    maxIndex = j;
                }
            }
            // Intercambiar los eventos en las posiciones i y maxIndex
            Evento temp = eventos[i];
            eventos[i] = eventos[maxIndex];
            eventos[maxIndex] = temp;
        }
    }

    //---------------------------------------------------------------------------------------------------
    //SELECCION EQUIPO B
    private void ordenarPorEquipoB(Evento[] eventos) {
        for (int i = 0; i < eventos.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < eventos.length; j++) {
                if (eventos[j].getEquipoB().compareTo(eventos[maxIndex].getEquipoB()) > 0) {
                    maxIndex = j;
                }
            }
            // Intercambiar los eventos en las posiciones i y maxIndex
            Evento temp = eventos[i];
            eventos[i] = eventos[maxIndex];
            eventos[maxIndex] = temp;
        }
    }
    
    //---------------------------------------------------------------------------------------------------
    private void mostrarEventosOrdenados(Evento[] eventosOrdenados) {
        // Limpiar tabla
        DefaultTableModel model = (DefaultTableModel) tabla.getModel();
        model.setRowCount(0);

        // Mostrar los eventos ordenados en la tabla
        for (Evento evento : eventosOrdenados) {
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
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> EquipoCombobox;
    private javax.swing.JButton OrdenarButton;
    private javax.swing.JButton SalirButton;
    private javax.swing.JComboBox<String> SeleccionCombobox;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
