import java.util.Scanner;

public class Metodos {
    Scanner sc = new Scanner(System.in);

    public ObjComida[][] IngresarPedidos(int n) {
        ObjComida[][] m = new ObjComida[n][n];
        Metodos M = new Metodos();
        int TipoComida = 0;
        int Cantidad = 0;
        Double PrecioFinal = 0.0;
        Double PrecioUnitario = 0.0;
        String Descripcion = "";
        String Tamaño = "";

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {

                System.out.println("Bienvenidos al expendio de Comidas rapida para el parcial");
                System.out.println("Seleccione el tipo de Comida");
                System.out.println("1. Perro");
                System.out.println("2. Perra");
                System.out.println("3. Pizza");
                System.out.println("4. Salchipapa");
                System.out.println("5. Hamburgesa");
                TipoComida = M.ValidarEntero(sc);

                System.out.println("Ingrese el tamaño");
                System.out.println("1. Pequeño");
                System.out.println("2. Mediano");
                System.out.println("3. Grande");
                TipoComida = M.ValidarEntero(sc);

                System.out.println("Ingrese la cantidad: ");
                Cantidad=sc.nextInt();
                System.out.println("Ingrese el precio: ");
                PrecioUnitario=sc.nextDouble();
                PrecioFinal= Cantidad*PrecioUnitario;  
                ObjComida o = new ObjComida(TipoComida, Cantidad, PrecioFinal, PrecioUnitario, Tamaño);
                m[i][j]=o;


            }
        }

        return m;

    }

    public int ValidarEntero(Scanner sc) {

        while (!sc.hasNextInt()) {
            System.out.println("por favor ingrese un numero valido");
        }

        return sc.nextInt();

    }
}
