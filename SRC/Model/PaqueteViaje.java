package SRC.Model;

import java.beans.DesignMode;

public class PaqueteViaje {
    public String idPaquete;
    public String destino;
    public double precioBase;
    public int cantidadDisponible;

    public PaqueteViaje(String idPaquete, String destino, double precioBase, int cantidadDisponible) {
        this.idPaquete = idPaquete;
        this.destino = destino;
        this.precioBase = precioBase;
        this.cantidadDisponible = cantidadDisponible;
    }
    public String getIdPaquete() {
        return idPaquete;
    }
    public void setIdPaquete(String idPaquete) {
        this.idPaquete = idPaquete;
    }
    public String getDestino() {
        return destino;
    }
    public void setDestino(String destino) {
        this.destino = destino;
    }
    public double getPrecioBase() {
        return precioBase;
    }
    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }
    public int getCantidadDisponible() {
        return cantidadDisponible;
    }
    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    public String infoPaquetes(){
        String info="id paquete "+idPaquete+" Destino:"+destino+" Precio Base"+precioBase+"$";
        return info;
    }
    
}
