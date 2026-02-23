
import java.util.Scanner;
public class PedirDatos{
    static  Scanner sc = new Scanner(System.in);

    public static String pedirCadena(String mensaje){
        String cadenaTemporal = "";
        while(cadenaTemporal.equals("")){
            System.out.println(mensaje);
            cadenaTemporal = sc.nextLine();
            if (cadenaTemporal.equals("")) {
                System.out.println("Debe de "+mensaje+" no debes de dejarlo vacio");
            }
        }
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

    public static double pedirDecimal(String mensaje){
        double numeroTemporal = 0;
        while (numeroTemporal <= 0) {
            System.out.println(mensaje);
            numeroTemporal = sc.nextDouble();
            if (numeroTemporal <= 0) {
                System.out.println("El numero debe de ser positivo");
            }
        }
        return numeroTemporal;
    }

    public static void main(String[] args) {

        String nombre = pedirCadena("Ingresa tu nombre");
        int edad = pedirEntero("Ingresa tu edad");
        double peso = pedirDecimal("Ingresa tu peso");


        System.out.println("Tu nombre es "+nombre);
        System.out.println("Tu edad es "+edad);
        System.out.println("Tu peso es "+peso);


    }
}