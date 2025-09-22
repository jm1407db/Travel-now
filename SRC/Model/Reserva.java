package SRC.Model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Reserva {
    private String idReserva;
    private LocalDateTime fechaReserva;
    private LocalDateTime fechaViaje;
    private double costoTotal;
    private Cliente cliente;
    private ArrayList<PaqueteViaje>listaPaqueteViajes;

    
    public Reserva(String idReserva, Cliente cliente ,Byte diasDespues) {
        this.idReserva = idReserva;
        this.fechaReserva = LocalDateTime.now();
        this.fechaViaje = fechaReserva.plusDays(diasDespues);
        this.costoTotal = 0;
        this.cliente = cliente;
        this.listaPaqueteViajes = new ArrayList<>();
    }
    public String getIdReserva() {
        return idReserva;
    }
    public void setIdReserva(String idReserva) {
        this.idReserva = idReserva;
    }
    public String getFechaReserva() {
        DateTimeFormatter format= DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return fechaReserva.format(format);
    }
    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }
    public String getFechaViaje() {
        DateTimeFormatter format= DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return fechaViaje.format(format);
    }
    public void setFechaViaje(LocalDateTime fechaViaje) {
        this.fechaViaje = fechaViaje;
    }
    public double getCostoTotal() {
        return costoTotal;
    }
    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public void setListaPaqueteViajes(PaqueteViaje paqueteViaje) {
        this.listaPaqueteViajes.add(paqueteViaje);
    }

    

}
