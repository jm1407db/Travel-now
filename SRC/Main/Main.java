package SRC.Main;

import javax.swing.JOptionPane;

import SRC.Model.Admin;
import SRC.Model.Cliente;
import SRC.Model.Reserva;

class Main {
    public static void main(String[] args) {
        Admin admin= new Admin();
        Byte Menu=12;
        do {
            JOptionPane.showMessageDialog(null, "Bienvenido a Travel now", null, 0);
            String idCliente=JOptionPane.showInputDialog(null, "Porfavor escriba un id o identificador", null, 0);
            String nameCliente=JOptionPane.showInputDialog(null, "Porfavor escriba su nombre");
            String correoCliente=JOptionPane.showInputDialog(null, "Por Favor escriba su correo");
            String telefonoCliente=JOptionPane.showInputDialog(null, "Porfavor escriba su telefono");
            Cliente cliente =new Cliente(idCliente, nameCliente, correoCliente, telefonoCliente);
            do {
                Menu=Byte.parseByte(JOptionPane.showInputDialog(null, "Presiona 1 si quieres hacer una reserva, Presiona 2 si quieres asignar un metodo de pago, Presiona 3 si quieres ver todas al reservas hechas , Presion 0 para salir "));
                switch (Menu) {
                    case 1:
                    
                        String idreserva=JOptionPane.showInputDialog(null, "Escriba un id para la reserva");
                        byte diasdespues=Byte.parseByte(JOptionPane.showInputDialog(null, "Escriba cuantos dias despues de la fecha actual va a ahcer el viaje"));
                        Reserva reserva= new Reserva( idreserva,cliente,diasdespues);
                        byte menuPaquete=12;
                        do{
                            menuPaquete=Byte.parseByte(JOptionPane.showInputDialog(null, "A continuacion puede ver nuestros paquetes \n "+admin.showInfoPaquetes()+"\n Escriba el id del paquete para seleccionarlo"));
                            if (admin.searchPaqueteViaje(idCliente)!=null) {
                                reserva.setListaPaqueteViajes(admin.searchPaqueteViaje(idreserva));
                                admin.searchPaqueteViaje(idCliente).setCantidadDisponible((admin.searchPaqueteViaje(idCliente).cantidadDisponible)-1);
                                reserva.setCostoTotal(reserva.getCostoTotal()+admin.searchPaqueteViaje(idreserva).getPrecioBase());
                            }
                            else{
                                JOptionPane.showMessageDialog(null, "No se encontro el paquete");
                            }
                            Menu=Byte.parseByte(JOptionPane.showInputDialog(null, "Presiona 1 si quieres añadir otro paquete, Presiona 2 si quieres regresar al menu, presiona 0 si quieres salir"));
                        } while (Menu==1);

                        break;
                    case 2:
                        
                        break;
                    case 3:
                        JOptionPane.showMessageDialog(null, "Las reservas hechas por el usuario "+cliente.getNombre()+" son:"+ cliente.infoReservas());
                         Menu=Byte.parseByte(JOptionPane.showInputDialog(null, "Presiona 2 si quieres regresar al menu, presiona 0 si quieres salir"));
                    
                        break;
                }
    
            } while (Menu==2);
        } while (Menu!=0    );
    }
    
}