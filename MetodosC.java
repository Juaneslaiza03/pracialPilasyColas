import java.util.Queue;
import java.util.Scanner;

public class MetodosC {
    Scanner sc = new Scanner(System.in);

    public Queue<ObjoCola> LlenarCola(Queue<ObjoCola> Cola) {
        Validaciones V = new Validaciones();
        boolean bandera = true;
        int opt = 0, turno = 1;

        while (bandera) {
            ObjoCola o = new ObjoCola();

            o.setId(turno);
            System.out.println("Ingrese su nombre");
            o.setNombre(V.ValidarCaracteres(sc));
            System.out.println("Copie el Tipo de servicio 1.Retiro 2.Consignacion 3.Asesoria");
            o.setTpServicio(V.ValidarCaracteres(sc));
            System.out.println("---------------------LA HORA SE INGRESA TIPO MILITAR----------------------");
            System.out.println("---------------------SE INGRESA ASI:  00:00 ||09:10 || 15:20---------------------");
            o.setHora(V.esHoraValida(sc));

            Cola.offer(o);
            turno++;

            System.out.println("Desea ingresar otro registro mas 1.SI 2.NO : ");
            opt = V.ValidarEntero(sc);
            opt = V.ValidarRango(1, 2, opt, sc);

            if (opt == 2) {
                bandera = false;
            }

        }

        return Cola;
    }

    
    /*public Queue<ObjoCola> atender(Queue<ObjoCola> c) {
        c.remove();
        return c;
    }*/

    public Queue<ObjoCola> atender1(Queue<ObjoCola> c) {

        int turno = c.peek().getId();
        for (ObjoCola o : c) {
            if (o.getId() == turno) {
                o.setAtendido(true);
            }
        }

        return c;
    }

    public void mostrarAtendidos(Queue<ObjoCola> atendidos, int opt) {
        if (atendidos.isEmpty()) {
            System.out.println("No hay clientes atendidos.");
            return;
        }
        System.out.println("=== HISTORIAL DE ATENDIDOS ===");
        for (ObjoCola o : atendidos) {
            if (opt == 1) {
                if (o.isAtendido()) {
                    System.out.println("Turno: " + o.getId());
                    System.out.println("Nombre: " + o.getNombre());
                    System.out.println("Servicio: " + o.getTpServicio());
                    System.out.println("-----------------------------------");
                }
            } else {
                if (!o.isAtendido()) {
                    System.out.println("Turno: " + o.getId());
                    System.out.println("Nombre: " + o.getNombre());
                    System.out.println("Servicio: " + o.getTpServicio());
                    System.out.println("-----------------------------------");
                }

            }

        }

    }

    public Queue<ObjoCola> VerSiguiente(Queue<ObjoCola> mostrar) {

        if (mostrar.isEmpty()) {
            System.out.println("No hay clientes en la fila: ");
        } else {
            ObjoCola siguiente = mostrar.peek(); // obtiene el primero sin eliminarlo
            System.out.println("=== SIGUIENTE CLIENTE ===");
            System.out.println(" Turno ingresado: " + siguiente.getId());
            System.out.println(" Nombre ingresado: " + siguiente.getNombre());
            System.out.println(" Servicio solicitado: " + siguiente.getTpServicio());
        }
        return mostrar;
    }

    public void VerColaActual(Queue<ObjoCola> cola) {
        if (cola.isEmpty()) {
            System.out.println("No hay clientes en espera.");
        } else {
            System.out.println("=== CLIENTES EN ESPERA ===");
            for (ObjoCola cliente : cola) {
                System.out.println("--------------------------------------------");
                System.out.println(" Turno ingresado: " + cliente.getId());
                System.out.println(" Nombre ingresado: " + cliente.getNombre());
                System.out.println(" Servicio solicitado: " + cliente.getTpServicio());
                System.out.println("--------------------------------------------\n");
            }
        }
    }

}
