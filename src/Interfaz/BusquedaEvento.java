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
import javax.swing.*;
import java.awt.*;
import java.util.Iterator;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class BusquedaEvento extends javax.swing.JFrame {

    private LinkedList<Evento> listaEventos;//lista linkedlist
    private DefaultTableModel modeloTabla;//modelo de la tabla
    //-----------------------------------------------------------------------------------
    public BusquedaEvento(LinkedList<Evento> listaEventos) {
        initComponents();
        this.listaEventos = listaEventos;

        //---------------------------------------------------------------------------------------------------
        //ANADIR JTABLE POR CODIGO
        JScrollPane scrollPane = crearTablaEventos();

        //TAMANO DEL JTABLE DE DATOS
        scrollPane.setBounds(15, 50, 500, 425);
        
        panel1.add(scrollPane);

        //---------------------------------------------------------------------------------------------------
        //CARGAR COMBOBOX CON LOS ANIOS
        for (int i = 1900; i <= 2024; i++) { // Cambiara el 2024 al año actual si es necesario / menos o igual de 2024
            AnioCombobox.addItem(String.valueOf(i));
        }
        //---------------------------------------------------------------------------------------------------
        //CARGAR COMBOBOX CON LOS MESES
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto",
            "Septiembre", "Octubre", "Noviembre", "Diciembre"};

        for (String mes : meses) {
            MesCombobox.addItem(mes);//meses de busqueda
        }
        for (String mes : meses) {
            MesEditableCombobox.addItem(mes);//meses de edicion
        }
        //---------------------------------------------------------------------------------------------------
        //HORA EDITABLE
        for (int i = 0; i < 24; i++) {//menos de 24h al dia 
            for (int j = 0; j < 60; j += 30) {
                HoraCombobox.addItem(String.format("%02d:%02d", i, j));
            }
        }
        //---------------------------------------------------------------------------------------------------
        //DEPORTE EDITABLE
        String[] deportes = {"Fútbol", "Béisbol", "Voleibol", "Básquetbol", "Fútbol Americano",
            "Balonmano", "Rugby", "Hockey"};

        for (String deporte : deportes) {
            DeporteCombobox.addItem(deporte);
        }
        //---------------------------------------------------------------------------------------------------
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new java.awt.Panel();
        AnioCombobox = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        MesCombobox = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        GuardarButton = new javax.swing.JButton();
        CancelarButton = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        IdTextField = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        AnioTextField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        MesEditableCombobox = new javax.swing.JComboBox<>();
        DiaCombobox = new javax.swing.JComboBox<>();
        HoraCombobox = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        DeporteCombobox = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        NombreTextField = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        PaisTextField = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        EquipoATextField = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        EquipoBTextField = new javax.swing.JTextField();
        BuscarButton = new javax.swing.JButton();
        SalirButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        panel1.setBackground(new java.awt.Color(255, 204, 51));

        AnioCombobox.setSelectedIndex(-1);
        AnioCombobox.setSelectedItem(null);

        jLabel1.setText("Seleccione el año");

        jLabel2.setText("Seleccione el mes");

        MesCombobox.setSelectedIndex(-1);
        MesCombobox.setSelectedItem(null);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Busqueda");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Edicion");

        GuardarButton.setBackground(new java.awt.Color(51, 255, 51));
        GuardarButton.setText("Guardar");
        GuardarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GuardarButtonActionPerformed(evt);
            }
        });

        CancelarButton.setBackground(new java.awt.Color(0, 204, 204));
        CancelarButton.setText("Cancelar");
        CancelarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelarButtonActionPerformed(evt);
            }
        });

        jLabel5.setText("ID del evento:");

        IdTextField.setEditable(false);

        jLabel6.setText("Año del evento:");

        jLabel7.setText("Mes del evento:");

        jLabel8.setText("Dia del evento:");

        jLabel9.setText("Hora del evento:");

        MesEditableCombobox.setSelectedIndex(-1);
        MesEditableCombobox.setSelectedItem(null);
        MesEditableCombobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MesEditableComboboxActionPerformed(evt);
            }
        });

        DiaCombobox.setSelectedIndex(-1);
        DiaCombobox.setSelectedItem(null);

        HoraCombobox.setSelectedIndex(-1);
        HoraCombobox.setSelectedItem(null);

        jLabel10.setText("Deporte:");

        DeporteCombobox.setSelectedIndex(-1);
        DeporteCombobox.setSelectedItem(null);

        jLabel11.setText("Nombre de la competicion:");

        jLabel12.setText("Pais de la competicion:");

        jLabel13.setText("Equipo A:");

        jLabel14.setText("Equipo B:");

        BuscarButton.setBackground(new java.awt.Color(255, 255, 0));
        BuscarButton.setText("Buscar");
        BuscarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BuscarButtonActionPerformed(evt);
            }
        });

        SalirButton.setBackground(new java.awt.Color(255, 102, 51));
        SalirButton.setText("Salir");
        SalirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(AnioCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(MesCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addComponent(BuscarButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel4)
                        .addGap(96, 96, 96))
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11)
                            .addComponent(jLabel12)
                            .addComponent(jLabel13)
                            .addComponent(jLabel14)
                            .addComponent(GuardarButton))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(HoraCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(EquipoATextField, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(PaisTextField, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(NombreTextField, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(EquipoBTextField, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(IdTextField, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(AnioTextField, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(MesEditableCombobox, javax.swing.GroupLayout.Alignment.LEADING, 0, 96, Short.MAX_VALUE)
                                .addComponent(DiaCombobox, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(DeporteCombobox, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(CancelarButton)
                            .addComponent(SalirButton))
                        .addContainerGap(64, Short.MAX_VALUE))))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(AnioCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(MesCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(BuscarButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel5)
                    .addComponent(IdTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel6)
                    .addComponent(AnioTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7)
                    .addComponent(MesEditableCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel8)
                    .addComponent(DiaCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(HoraCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel10)
                    .addComponent(DeporteCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel11)
                    .addComponent(NombreTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel12)
                    .addComponent(PaisTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel13)
                    .addComponent(EquipoATextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel14)
                    .addComponent(EquipoBTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(GuardarButton)
                    .addComponent(CancelarButton))
                .addGap(30, 30, 30)
                .addComponent(SalirButton)
                .addGap(28, 28, 28))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void MesEditableComboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MesEditableComboboxActionPerformed
        actualizarDias();//llamado del metodo
    }//GEN-LAST:event_MesEditableComboboxActionPerformed

    private void BuscarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BuscarButtonActionPerformed
        buscarEventos();//llamado del metodo 
    }//GEN-LAST:event_BuscarButtonActionPerformed

    private void SalirButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirButtonActionPerformed
        this.dispose();//Boton salir
    }//GEN-LAST:event_SalirButtonActionPerformed

    private void GuardarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GuardarButtonActionPerformed
        guardarCambios ();//llamado del metodo 
    }//GEN-LAST:event_GuardarButtonActionPerformed

    private void CancelarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelarButtonActionPerformed
        limpiarCamposEdicion();//llamado del metodo 
    }//GEN-LAST:event_CancelarButtonActionPerformed

    //---------------------------------------------------------------------------------------------------
    //METODO ACTUALIZAR DIAS SEGUN EL MES
    private void actualizarDias() {
        int mesSeleccionado = MesEditableCombobox.getSelectedIndex();
        int dias;
        
        
        //28/29 DIAS EN FEBRERO
        //Si es anio bisiesto
        if (mesSeleccionado == 1) {
            int anio = Integer.parseInt(AnioTextField.getText());
            dias = (anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0)) ? 29 : 28;
            
        //-----------------------------------------------------------------------------------
        //30 DIAS
        } else if (mesSeleccionado == 3 || mesSeleccionado == 5 || mesSeleccionado == 8 || mesSeleccionado == 10) {
            dias = 30;
            
        //-----------------------------------------------------------------------------------
        //31 DIAS (CASE 0,2,4,6,7,9,12)
        } else {
            dias = 31;
        }

        DiaCombobox.removeAllItems();
        for (int i = 1; i <= dias; i++) {
            DiaCombobox.addItem(String.valueOf(i));
        }
    }

    //---------------------------------------------------------------------------------------------------
    //BOTON BUSCAR
    //BUSCARA LOS EVENTOS CREADOS EN ESE ANIO Y MES
    private void buscarEventos() {
        
        modeloTabla.setRowCount(0);
        
        int anoSeleccionado = Integer.parseInt((String) AnioCombobox.getSelectedItem());
        String mesSeleccionado = (String) MesCombobox.getSelectedItem();

        Iterator<Evento> iterator = listaEventos.iterator();//iterator que recorre la coleccion
        
        while (iterator.hasNext()) {
            Evento evento = iterator.next();//compara los datos ingresados con los buscados
            if (evento.getAnio() == anoSeleccionado && evento.getMes().equals(mesSeleccionado)) {
                Object[] fila = {evento.getId(), evento.getAnio(), evento.getMes(), evento.getDia(), evento.getHora(), evento.getDeporte(), evento.getNombre(), evento.getPais(), evento.getEquipoA(), evento.getEquipoB()};
                modeloTabla.addRow(fila);//los anade a la table
            }
        }
    }

    //---------------------------------------------------------------------------------------------------
    //CREACION JTABLE 
    private JScrollPane crearTablaEventos() {
        String[] columnas = {"ID del evento", "Año", "Mes", "Día", "Hora", "Deporte", 
            "Competición", "País", "Equipo A", "Equipo B"};//anade sus titulos
        
        modeloTabla = new DefaultTableModel(columnas, 0);//modelo de la tabla
        JTable tabla = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tabla);

        configurarSeleccionTabla(tabla); // Llamamos al método para configurar la selección de la tabla.
        return scrollPane;
    }
    //---------------------------------------------------------------------------------------------------
    //SELECCIONAR UN EVENTO DEL JTABLE
    private void configurarSeleccionTabla(JTable tabla) {
        tabla.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {//manejara los cambios en la selección de la tabla
                
                if (!e.getValueIsAdjusting()) {
                    int filaSeleccionada = tabla.getSelectedRow();
                    if (filaSeleccionada != -1) {//Se verifica si se ha seleccionado alguna fila
                        cargarDatosEdicion(filaSeleccionada);
                        GuardarButton.setEnabled(true);
                    }
                }
            }
        });
    }
    //---------------------------------------------------------------------------------------------------
    //CARGA DE DATOS
    //CARGA LOS DATOS DATOS EN CADA CAMPO PARA EDITARLO
    //DESPUES DE SELECCIONAR EL EVENTO SE PUEDE EDITAR EN LOS ESPACIOS
    private void cargarDatosEdicion(int filaSeleccionada) {
        IdTextField.setText(modeloTabla.getValueAt(filaSeleccionada, 0).toString());
        AnioTextField.setText(modeloTabla.getValueAt(filaSeleccionada, 1).toString());
        MesEditableCombobox.setSelectedItem(modeloTabla.getValueAt(filaSeleccionada, 2).toString());
        DiaCombobox.setSelectedItem(modeloTabla.getValueAt(filaSeleccionada, 3).toString());
        HoraCombobox.setSelectedItem(modeloTabla.getValueAt(filaSeleccionada, 4).toString());
        DeporteCombobox.setSelectedItem(modeloTabla.getValueAt(filaSeleccionada, 5).toString());
        NombreTextField.setText(modeloTabla.getValueAt(filaSeleccionada, 6).toString());
        PaisTextField.setText(modeloTabla.getValueAt(filaSeleccionada, 7).toString());
        EquipoATextField.setText(modeloTabla.getValueAt(filaSeleccionada, 8).toString());
        EquipoBTextField.setText(modeloTabla.getValueAt(filaSeleccionada, 9).toString());
    }
    //---------------------------------------------------------------------------------------------------
    //GUARDAR CAMBIOS DE EDICION Y VALIDAR QUE GUARDA UN ANIO VALIDO 
    private void guardarCambios() {
        
        
      // Verificar si hay campos vacíos
    if (AnioTextField.getText().isEmpty() || IdTextField.getText().isEmpty() || NombreTextField.getText().isEmpty() ||
            PaisTextField.getText().isEmpty() || EquipoATextField.getText().isEmpty() || EquipoBTextField.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos antes de guardar los cambios", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
        // Validar el año antes de obtener su valor
    String anioIngresado = AnioTextField.getText();
    try {
        int ano = Integer.parseInt(anioIngresado);
        if (ano > 1900 && ano <= 9999) {
            // El año es válido
            int id = Integer.parseInt(IdTextField.getText());
            String mes = (String) MesEditableCombobox.getSelectedItem();
            int dia = Integer.parseInt((String) DiaCombobox.getSelectedItem());
            String hora = (String) HoraCombobox.getSelectedItem();
            String deporte = (String) DeporteCombobox.getSelectedItem();
            String nombre = NombreTextField.getText();
            String pais = PaisTextField.getText();
            String equipoA = EquipoATextField.getText();
            String equipoB = EquipoBTextField.getText();

            Iterator<Evento> iterator = listaEventos.iterator();
            
            while (iterator.hasNext()) {
                Evento evento = iterator.next();
                if (evento.getId() == id) {
                    evento.setAnio(ano);
                    evento.setMes(mes);
                    evento.setDia(dia);
                    evento.setHora(hora);
                    evento.setDeporte(deporte);
                    evento.setNombre(nombre);
                    evento.setPais(pais);
                    evento.setEquipoA(equipoA);
                    evento.setEquipoB(equipoB);
                    break;
                }
            }

            JOptionPane.showMessageDialog(this, "Cambios guardados exitosamente");
            limpiarCamposEdicion();//LLAMADO DEL METODO 
            buscarEventos();//LLAMADO DEL METODO
        } else {
            JOptionPane.showMessageDialog(this, "Ingrese un año válido (mayor a 1900 y de 4 dígitos)", "Error", JOptionPane.ERROR_MESSAGE);
            AnioTextField.requestFocus();
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Ingrese un año válido (mayor a 1900 y de 4 dígitos)", "Error", JOptionPane.ERROR_MESSAGE);
        AnioTextField.requestFocus();
    }
    }
    //---------------------------------------------------------------------------------------------------
    //LIMPIAR CAMPOS DE CAMBIOS DE EDICION 
    private void limpiarCamposEdicion() {
        IdTextField.setText("");
        AnioTextField.setText("");
        MesEditableCombobox.setSelectedIndex(0);
        DiaCombobox.removeAllItems();
        HoraCombobox.setSelectedIndex(0);
        DeporteCombobox.setSelectedIndex(0);
        NombreTextField.setText("");
        PaisTextField.setText("");
        EquipoATextField.setText("");
        EquipoATextField.setText("");
        GuardarButton.setEnabled(false);
    }
     //---------------------------------------------------------------------------------------------------



    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> AnioCombobox;
    private javax.swing.JTextField AnioTextField;
    private javax.swing.JButton BuscarButton;
    private javax.swing.JButton CancelarButton;
    private javax.swing.JComboBox<String> DeporteCombobox;
    private javax.swing.JComboBox<String> DiaCombobox;
    private javax.swing.JTextField EquipoATextField;
    private javax.swing.JTextField EquipoBTextField;
    private javax.swing.JButton GuardarButton;
    private javax.swing.JComboBox<String> HoraCombobox;
    private javax.swing.JTextField IdTextField;
    private javax.swing.JComboBox<String> MesCombobox;
    private javax.swing.JComboBox<String> MesEditableCombobox;
    private javax.swing.JTextField NombreTextField;
    private javax.swing.JTextField PaisTextField;
    private javax.swing.JButton SalirButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private java.awt.Panel panel1;
    // End of variables declaration//GEN-END:variables
}
