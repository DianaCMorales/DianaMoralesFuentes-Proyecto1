
package Interfaz;

class Evento {
    private int id;
    private int anio;
    private String mes;
    private int dia;
    private String hora;
    private String deporte;
    private String nombre;
    private String pais;
    private String equipoA;
    private String equipoB;

    public Evento(int id, int anio, String mes, int dia, String hora, String deporte, String nombre, String pais, String equipoA, String equipoB) {
        this.id = id;
        this.anio = anio;
        this.mes = mes;
        this.dia = dia;
        this.hora = hora;
        this.deporte = deporte;
        this.nombre = nombre;
        this.pais = pais;
        this.equipoA = equipoA;
        this.equipoB = equipoB;
    } 
       //-----------------------------------------------------------------------------------
    //GETTERS (MOSTRARAN EL VALOR)
    public int getId() {
        return id;
    }
    
    public int getAnio() {
        return anio;
    }
    
    public String getMes() {
        return mes;}
    
     public int getDia() {
        return dia;
    }
      public String getHora() {
        return hora;
    }
      public String getDeporte() {
        return deporte;
    }
      public String getNombre() {
        return nombre;
    }
      public String getPais() {
        return pais;
    }
      public String getEquipoA() {
        return equipoA;
    }

       public String getEquipoB() {
        return equipoB;
    }
       
    //-----------------------------------------------------------------------------------
    //SETTERS (ASIGNAN EL VALOR)
       public void setId(int id) {
        this.id = id;
    }
       public void setAnio(int anio) {
        this.anio = anio;
    }
       public void setMes(String mes) {
        this.mes = mes;
    }
       public void setDia(int dia) {
        this.dia = dia;
    }
       
     public void setHora(String hora) {
        this.hora = hora;
    }
     public void setDeporte(String deporte) {
        this.deporte = deporte;
    }
     public void setNombre(String nombre) {
        this.nombre = nombre;
    }
     public void setPais(String pais) {
        this.pais = pais;
    }
      public void setEquipoA(String equipoA) {
        this.equipoA = equipoA;
    }
      public void setEquipoB(String equipoB) {
        this.equipoB = equipoB;
    }
   //-----------------------------------------------------------------------------------
      
    @Override
      public String toString() {
        return "Evento{" +
                "ano=" + anio +
                ", mes='" + mes + '\'' +
                ", dia='" + dia + '\'' +
                ", hora='" + hora + '\'' +
                ", deporte='" + deporte + '\'' +
                ", nombre='" + nombre + '\'' +
                ", pais='" + pais + '\'' +
                ", equipoA='" + equipoA + '\'' +
                ", equipoB='" + equipoB + '\'' +
                '}';
    }
}
 


