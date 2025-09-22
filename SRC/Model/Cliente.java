package SRC.Model;

import java.util.ArrayList;

public class Cliente {
    private String id;
    private String nombre;
    private String correo;
    private String telefono;
    private ArrayList<Reserva>listaReservas;
    
    public Cliente(String id, String nombre, String correo, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.listaReservas= new ArrayList<>();
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public void setListaReservas(Reserva reserva) {
        this.listaReservas.add(reserva);
    }

    public String infoReservas(){
        String info="";
        for (Reserva reserva : listaReservas) {
            info+="\n Id reserva="+reserva.getIdReserva()+" Cliente "+reserva.getCliente()+" fecha reserva="+reserva.getFechaReserva()+"  fecha Viaje"+reserva.getFechaViaje() +"costo total "+reserva.getCostoTotal();
        }
        return info;
    }
    
}
