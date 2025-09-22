package SRC.Model;

import java.util.ArrayList;

public class Admin {
    private ArrayList<PaqueteViaje>listaPaqueteViajes;

    public Admin() {
        this.listaPaqueteViajes = LoadPaquetes.CargarPaquetes("PaquetesViaje.txt");
    }

    public String showInfoPaquetes(){
        String info="";
        for (PaqueteViaje paqueteViaje : listaPaqueteViajes) {
            info += "\n id Paquete="+paqueteViaje.getIdPaquete()+" Destino ="+paqueteViaje.getDestino()+" Precio Base Paquete "+paqueteViaje.precioBase+"$"+"  Cantidad disponible="+paqueteViaje.cantidadDisponible;
        }
        return info;
    }

    public PaqueteViaje searchPaqueteViaje(String id){
        for (PaqueteViaje paqueteViaje : listaPaqueteViajes) {
            if (paqueteViaje.idPaquete.equals(id)) {
                return paqueteViaje;
            }
        }
        return null;
    }
    

}
