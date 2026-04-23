import java.util.Scanner;
import java.util.Stack;

public class Metodos {
    Scanner sc = new Scanner(System.in);

    public Stack<Objpagina> Llenarpila(Stack<Objpagina> Pila) {
        boolean bandera = true;
        int opt = 0;
        Validaciones V = new Validaciones();

        while (bandera) {
            Objpagina o = new Objpagina();
            System.out.println("Ingrese la url de la pagina:");
            o.setUrl(V.ValidarUrl(sc));

            System.out.println("Ingrese el titulo la pagina web: ");
            o.setTitulo(V.ValidarCaracteres(sc));

            System.out.println("------------LA FECHA SE INGRESA ASI DIA/MES/AÑO --------------");
            System.out.println("---------------------EJEMPLO 12/01/1987-----------------");
            System.out.println("Ingrese la fecha: ");
            o.setFecha(V.ValidarFecha(sc));

            Pila.push(o);

            System.out.println("Desea ingresar otro registro mas 1.SI 2.NO : ");
            opt = V.ValidarEntero(sc);
            opt = V.ValidarRango(1, 2, opt, sc);

            if (opt == 2) {
                bandera = false;
            }

        }

        return Pila;
    }

 

    public void mostrarHistorial(Stack<Objpagina> historial) {
        if (historial.isEmpty()) {
            System.out.println("Historial vacío.");
            return;
        }

        System.out.println("=== HISTORIAL ===");
        for (Objpagina o : historial) {
            
            System.out.println("------------------------------------------------");
            System.out.println(" La url ingresada es:  " + o.getUrl());
            System.out.println(" El titulo ingresado es:  " + o.getTitulo());
            System.out.println(" La Fecha ingresada es:  " + o.getFecha());
            System.out.println("-------------------------------------------------\n");
        }
    }

    public void retroceder(Stack<Objpagina> historial) {
        if (historial.size() <= 1) {
            System.out.println("No hay páginas anteriores.");
            return;
        }

       
        historial.pop();

        
        Objpagina anterior = historial.peek();
        System.out.println("Volviste a: " + anterior.getUrl());
    }

}
