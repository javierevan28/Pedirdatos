
import java.util.Scanner;
public class PedirDatos{
    static  Scanner sc = new Scanner(System.in);

    public static String pedirCadena(String mensaje){
        String cadenaTemporal;
        System.out.println(mensaje);
        cadenaTemporal = sc.nextLine();
        return cadenaTemporal;
    }

    public static int pedirEntero(String mensaje){
        int numeroTemporal = 0;
        while (numeroTemporal <= 0) {
            System.out.println(mensaje);
            numeroTemporal = sc.nextInt();
            if (numeroTemporal <= 0) {
                System.out.println("El numero debe de ser positivo");
                sc.next(); 
            }
        }
        return numeroTemporal;
    }
    public static void main(String[] args) {
        String nombre = pedirCadena("Ingresa tu nombre");
        System.out.println("tu nombre es "+nombre);
        int numero = pedirEntero("Ingresa un numero");
        System.out.println("El numero es "+numero);
    }
}