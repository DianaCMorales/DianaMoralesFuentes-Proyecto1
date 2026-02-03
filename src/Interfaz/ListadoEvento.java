/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 1: Registro de Eventos Deportivos
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
//-----------------------------------------------------------------------------------
package Interfaz;
//-----------------------------------------------------------------------------------
//LIBRERIAS NECESARIAS
import java.awt.BorderLayout;
import java.util.Iterator;
import java.util.LinkedList;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
//-----------------------------------------------------------------------------------

public class ListadoEvento extends javax.swing.JFrame {

    private LinkedList<Evento> listaEventos;//CREACION DEL LA LISTA LINKEDLIST

    public ListadoEvento(LinkedList<Evento> listaEventos) {
        //initComponents();
        this.listaEventos = listaEventos;
        
        //-----------------------------------------------------------------------------------
        //CREACION DE LA TABLA POR MEDIO DE CODIGO 
        
        setTitle("Listado de Eventos Deportivos");
        setSize(800, 400);//tamano que tendra la tabla
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        //Titulos que tendra la tabla segun sea la columna
        String[] columnas = {"ID", "Año", "Mes", "Día", "Hora", "Deporte",
            "Competición", "País", "Equipo A", "Equipo B"};
        
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);//modelo de la tabla
        JTable tabla = new JTable(modelo);
        
        //-----------------------------------------------------------------------------------
        //ITERATOR
        //Creacion iterator que va recorrer la coleccion de la lista
        Iterator<Evento> iterator = listaEventos.iterator();
        
        while (iterator.hasNext()) {
            Evento evento = iterator.next();
            Object[] fila = {evento.getId(), evento.getAnio(), evento.getMes(), evento.getDia(), evento.getHora(),
                evento.getDeporte(), evento.getNombre(), evento.getPais(), evento.getEquipoA(), evento.getEquipoB()};
            modelo.addRow(fila);
            //Anade cada dato en cada una de las columnas
        }

        JScrollPane scrollPane = new JScrollPane(tabla);
        add(scrollPane, BorderLayout.CENTER);//indica que el JScrollPane debe colocarse 
        //en el centro del contenedor principal

        setVisible(true);
    }
        //-----------------------------------------------------------------------------------


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 726, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 434, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents



    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
