import java.util.Scanner;
import java.util.Stack;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Validaciones V = new Validaciones();
        Metodos m = new Metodos();
        Stack<Objpagina> p = new Stack<>();
        int opt = 0;
        boolean seguir = true;

        while (seguir) {

            System.out.println("----------------MENU-----------------");
            System.out.println("INDIQUE QUE OPCION LE GUSTARIA EJECUTAR:\n");
            System.out.println("1. Llenar Pila: ");
            System.out.println("2. Mostrar Historial Actual: ");
            System.out.println("3. retroceder");
            System.out.println("4. Salir");
            System.out.println("---------------------------------------");
            opt = V.ValidarEntero(sc);
            opt = V.ValidarRango(1, 5, opt, sc);

            switch (opt) {
                case 1:

                    p = m.Llenarpila(p);

                    break;
                case 2:

                    m.mostrarHistorial(p);
                    break;

                case 3:

                    m.retroceder(p);
                    break;

                case 4:
                    System.out.println("Gracias por venir");
                    seguir = false;
                    break;

                default:
                    System.out.println("ingrese uns opcion valida");
                    break;
            }

        }
    }
}
