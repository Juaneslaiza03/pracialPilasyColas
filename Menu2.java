import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Menu2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MetodosC c = new MetodosC();
        Validaciones V = new Validaciones();
        Queue<ObjoCola> p = new LinkedList<>();
        int opt = 0;
        boolean siguente = true;

        while (siguente) {
            System.out.println("----------------MENU-----------------");
            System.out.println("INDIQUE QUE OPCION LE GUSTARIA EJECUTAR:\n");
            System.out.println("1. Llenar Cola: ");
            System.out.println("2. atender al cliente: ");
            System.out.println("3. ver siguiente cliente");
            System.out.println("4. ver cola actual");
            System.out.println("5. ver atendidos ");
            System.out.println("6. ver pendientes");
            System.out.println("7. Salir");
            System.out.println("---------------------------------------");
            opt = V.ValidarEntero(sc);
            opt = V.ValidarRango(1, 7, opt, sc);

            switch (opt) {
                case 1:
                    
                    p = c.LlenarCola(p);
                    break;
                case 2:
                    
                    p = c.atender1(p);                 
                    break;

                case 3:
                    
                    c.VerSiguiente(p);
                    break;

                case 4:
                    
                    c.VerColaActual(p);
                    break;

                case 5:
                    c.mostrarAtendidos(p,1);
                    break;
                case 6:
                   c.mostrarAtendidos(p,2);
                    break;
                case 7:
                    System.out.println("Gracias por venir");
                    siguente = false;
                    break;

                default:
                    System.out.println("ingrese uns opcion valida");
                    break;
            }

        }
    }
}
