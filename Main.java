import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArbolBST arbol = new ArbolBST();
        int opcion;

        do {
            System.out.println("\n    SISTEMA BST - FEDEGAN CASANARE    ");
            System.out.println("1. Insertar una finca");
            System.out.println("2. Insertar multiples fincas");
            System.out.println("3. Buscar finca por codigo ICA");
            System.out.println("4. Recorrido PreOrden");
            System.out.println("5. Recorrido InOrden");
            System.out.println("6. Recorrido PostOrden");
            System.out.println("7. Mostrar altura y total de fincas");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese su codigo ICA entero: ");
                    int dato = sc.nextInt();
                    System.out.print("Ingrese Nombre Finca: ");
                    String nombreFinca = sc.next();
                    System.out.print("Ingrese Nombre Municipio: ");
                    String municipio = sc.next();
                    arbol.insertar(dato, nombreFinca, municipio);
                    System.out.println("Dato " + dato + " insertado.");
                    break;

                case 2:
                    System.out.print("Cuantos datos desea ingresar? ");
                    int n = sc.nextInt();
                    for (int i = 1; i <= n; i++) {
                        System.out.print("Dato " + i + " - Codigo ICA: ");
                        int valor = sc.nextInt();
                        System.out.print("Dato " + i + " - Nombre Finca: ");
                        String nFinca = sc.next();
                        System.out.print("Dato " + i + " - Municipio: ");
                        String mun = sc.next();
                        arbol.insertar(valor, nFinca, mun);
                    }
                    System.out.println(n + " datos insertados correctamente.");
                    break;

                case 3:
                    System.out.print("Ingrese codigo ICA a buscar: ");
                    int codigo = sc.nextInt();
                    NodoBST resultado = arbol.buscar(codigo);
                    if (resultado != null)
                        System.out.println("Encontrado: " + resultado);
                    else
                        System.out.println("Codigo " + codigo + " no registrado.");
                    break;

                case 4:
                    arbol.preOrden();
                    break;

                case 5:
                    arbol.inOrden();
                    break;

                case 6:
                    arbol.postOrden();
                    break;

                case 7:
                    System.out.println("Total fincas registradas: " + arbol.contarNodos());
                    System.out.println("Altura del BST:           " + arbol.altura() + " niveles");
                    break;

                case 8:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida. Intente de nuevo.");
            }

        } while (opcion != 8);

        sc.close();
    }
}