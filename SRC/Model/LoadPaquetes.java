package SRC.Model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public final class LoadPaquetes {
    public static ArrayList<PaqueteViaje> CargarPaquetes(String PathFile){
        ArrayList<PaqueteViaje>Paquetes= new ArrayList<>();
        try(BufferedReader bufer= new BufferedReader(new FileReader(PathFile))) {
            String line;
            while ((line=bufer.readLine())!=null) {
                String[]values=line.split(",");
                String id=values[0];
                String destino=values[1];
                double precioBase=Double.parseDouble(values[2]);
                int cantidadDisponible=Integer.parseInt(values[3]);
                Paquetes.add(new PaqueteViaje(id, destino, precioBase, cantidadDisponible));
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
        return Paquetes;
    }
}
