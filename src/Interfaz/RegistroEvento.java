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
import java.util.Random;
import javax.swing.JOptionPane;
//-----------------------------------------------------------------------------------
public class RegistroEvento extends javax.swing.JFrame {
    Random num = new Random ();//numero aleatorio para el ID
    private int contador = 1;//numero consecutivo para el ID (OBLIGATORIO)
    
  private final LinkedList<Evento> listaEventos;//creacion del linkedList
    
    public RegistroEvento(LinkedList<Evento> listaEventos, int contador) {
        initComponents();
        this.listaEventos = listaEventos;
        this.contador = contador;
    }
 
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new java.awt.Panel();
        jLabel4 = new javax.swing.JLabel();
        IDLabel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        IDAleatorioButton = new javax.swing.JButton();
        GuardarButton = new javax.swing.JButton();
        SalirButton = new javax.swing.JButton();
        IdTextField = new javax.swing.JTextField();
        AnioTextField = new javax.swing.JTextField();
        MesCombobox = new javax.swing.JComboBox<>();
        DiaCombobox = new javax.swing.JComboBox<>();
        HoraCombobox = new javax.swing.JComboBox<>();
        EquipoATextField = new javax.swing.JTextField();
        EquipoBTextField = new javax.swing.JTextField();
        NombreTextField = new javax.swing.JTextField();
        PaisTextField = new javax.swing.JTextField();
        DeporteCombobox = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        panel1.setBackground(new java.awt.Color(255, 255, 102));

        jLabel4.setText("Hora");

        IDLabel.setText("ID del evento ");

        jLabel1.setText("Año ");

        jLabel2.setText("Mes");

        jLabel3.setText("Dia");

        jLabel5.setText("Nombre de la competicion");

        jLabel6.setText("Deporte");

        jLabel7.setText("Equipo A");

        jLabel8.setText("Equipo B");

        jLabel9.setText("Pais de la competicion");

        IDAleatorioButton.setBackground(new java.awt.Color(0, 204, 204));
        IDAleatorioButton.setText("Generar ID");
        IDAleatorioButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IDAleatorioButtonActionPerformed(evt);
            }
        });

        GuardarButton.setBackground(new java.awt.Color(102, 255, 51));
        GuardarButton.setText("Guardar");
        GuardarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GuardarButtonActionPerformed(evt);
            }
        });

        SalirButton.setBackground(new java.awt.Color(255, 102, 102));
        SalirButton.setText("Salir");
        SalirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirButtonActionPerformed(evt);
            }
        });

        IdTextField.setEditable(false);
        IdTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IdTextFieldActionPerformed(evt);
            }
        });

        AnioTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AnioTextFieldActionPerformed(evt);
            }
        });

        MesCombobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" }));
        MesCombobox.setSelectedIndex(-1);
        MesCombobox.setSelectedItem(null);
        MesCombobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MesComboboxActionPerformed(evt);
            }
        });

        DiaCombobox.setSelectedIndex(-1);
        DiaCombobox.setSelectedItem(null);

        HoraCombobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "00:00", "00:30", "01:00", "01:30", "02:00", "02:30", "03:00", "03:30", "04:00", "04:30", "05:00", "05:30", "06:00", "06:30", "07:00", "07:30", "08:00", "08:30", "09:00", "09:30", "10:00", "10:30", "11:00", "11:30", "12:00", "12:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30", "17:00", "17:30", "18:00", "18:30", "19:00", "19:30", "20:00", "20:30", "21:00", "21:30", "22:00", "22:30", "23:00", "23:30" }));
        HoraCombobox.setSelectedIndex(-1);
        HoraCombobox.setSelectedItem(null);

        DeporteCombobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Fútbol.", "Béisbol.", "Voleibol.", "Básquetbol.", "Fútbol Americano.", "Balonmano.", "Rugby.", " Hockey." }));
        DeporteCombobox.setSelectedIndex(-1);
        DeporteCombobox.setSelectedItem(null);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("Registro Evento Deportivo ");

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(EquipoBTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(EquipoATextField, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panel1Layout.createSequentialGroup()
                                        .addGap(246, 246, 246)
                                        .addComponent(GuardarButton))
                                    .addGroup(panel1Layout.createSequentialGroup()
                                        .addGap(53, 53, 53)
                                        .addComponent(jLabel10)))
                                .addGap(18, 18, 18)
                                .addComponent(SalirButton)))
                        .addContainerGap(19, Short.MAX_VALUE))
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel9))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(PaisTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(NombreTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel6)
                            .addComponent(jLabel4)
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel1))
                                .addGap(65, 65, 65)
                                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(AnioTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(DiaCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(HoraCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(DeporteCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(MesCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addComponent(IDLabel)
                                .addGap(18, 18, 18)
                                .addComponent(IdTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)
                                .addComponent(IDAleatorioButton)))
                        .addGap(0, 125, Short.MAX_VALUE))))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(IDLabel)
                    .addComponent(IdTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(IDAleatorioButton))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(AnioTextField, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(MesCombobox, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(DiaCombobox, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(HoraCombobox, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(DeporteCombobox, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(NombreTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(PaisTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(EquipoATextField, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(EquipoBTextField, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(1, 1, 1)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SalirButton)
                    .addComponent(GuardarButton))
                .addGap(23, 23, 23))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void IDAleatorioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IDAleatorioButtonActionPerformed
         IdTextField.setText(String.valueOf(contador));
    }//GEN-LAST:event_IDAleatorioButtonActionPerformed
    
    private void IdTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IdTextFieldActionPerformed
        
    }//GEN-LAST:event_IdTextFieldActionPerformed

    private void MesComboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MesComboboxActionPerformed
        
        actualizarDias();//llamado del metodo 
        
    }//GEN-LAST:event_MesComboboxActionPerformed

    private void GuardarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GuardarButtonActionPerformed
      //BOTON GUARDAR
      //-----------------------------------------------------------------------------------
      // Verificar si algún campo está vacío o en blanco 
    if (AnioTextField.getText().isEmpty() || MesCombobox.getSelectedIndex() == -1 || DiaCombobox.getSelectedIndex() == -1 ||
            HoraCombobox.getSelectedIndex() == -1 || DeporteCombobox.getSelectedIndex() == -1 || NombreTextField.getText().isEmpty() ||
            PaisTextField.getText().isEmpty() || EquipoATextField.getText().isEmpty() || EquipoBTextField.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos antes de guardar el evento", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
        return;
    }
    //-----------------------------------------------------------------------------------
        //  VALIDAR EL ANIO >1900 Y DE 4 DIGITOS 
    // Validar el año antes de obtener su valor
    String anioIngresado = AnioTextField.getText();
    try {
        int anio = Integer.parseInt(anioIngresado);
        if (anio > 1900 && anio <= 9999) {
            // El año es válido
            // Continuar con la obtención de otros datos
            String mes = MesCombobox.getSelectedItem().toString();
            int dia = Integer.parseInt(DiaCombobox.getSelectedItem().toString());
            String hora = HoraCombobox.getSelectedItem().toString();
            String deporte = DeporteCombobox.getSelectedItem().toString();
            String nombre = NombreTextField.getText();
            String pais = PaisTextField.getText();
            String equipoA = EquipoATextField.getText();
            String equipoB = EquipoBTextField.getText();

            // Creara y guardara el evento nuevo creado 
            Evento evento = new Evento(contador, anio, mes, dia, hora, deporte, nombre, pais, equipoA, equipoB);
            listaEventos.add(evento);
            
            //mensaje que muestra si se creo 
            JOptionPane.showMessageDialog(this, "Evento registrado correctamente.");
            
            //limpiara los campos luego de crearse 
            limpiarFormulario();
            contador++;
        //-----------------------------------------------------------------------------------   
        } else {
            JOptionPane.showMessageDialog(this, "Ingrese un año válido (mayor a 1900 y de 4 dígitos)", "Error", JOptionPane.ERROR_MESSAGE);
            AnioTextField.requestFocus();
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Ingrese un año válido (mayor a 1900 y de 4 dígitos)", "Error", JOptionPane.ERROR_MESSAGE);
        AnioTextField.requestFocus();
    }
        
    }//GEN-LAST:event_GuardarButtonActionPerformed

    private void SalirButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirButtonActionPerformed
        this.dispose();
    }//GEN-LAST:event_SalirButtonActionPerformed

    private void AnioTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AnioTextFieldActionPerformed
       
    }//GEN-LAST:event_AnioTextFieldActionPerformed
     //-----------------------------------------------------------------------------------
    //METODO ACTUALIZA DIAS SEGUN LOS MESES DEL ANIO
    private void actualizarDias() {
        int mesSeleccionado = MesCombobox.getSelectedIndex();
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
    //-----------------------------------------------------------------------------------
    //LIMPIA LOS CAMPOS CADA QUE SE CREA UN EVENTO
    private void limpiarFormulario (){
        IdTextField.setText("");
        AnioTextField.setText("");
        NombreTextField.setText("");
        PaisTextField.setText("");
        EquipoATextField.setText("");
        EquipoBTextField.setText("");
        MesCombobox.setSelectedIndex(-1);
        HoraCombobox.setSelectedIndex(-1);
        DeporteCombobox.setSelectedIndex(-1);
        DiaCombobox.removeAllItems();
      //-----------------------------------------------------------------------------------
    
    }
    
    
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField AnioTextField;
    private javax.swing.JComboBox<String> DeporteCombobox;
    private javax.swing.JComboBox<String> DiaCombobox;
    private javax.swing.JTextField EquipoATextField;
    private javax.swing.JTextField EquipoBTextField;
    private javax.swing.JButton GuardarButton;
    private javax.swing.JComboBox<String> HoraCombobox;
    private javax.swing.JButton IDAleatorioButton;
    private javax.swing.JLabel IDLabel;
    private javax.swing.JTextField IdTextField;
    private javax.swing.JComboBox<String> MesCombobox;
    private javax.swing.JTextField NombreTextField;
    private javax.swing.JTextField PaisTextField;
    private javax.swing.JButton SalirButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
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
