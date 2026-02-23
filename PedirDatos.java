
import java.util.Scanner;
public class PedirDatos{
    static  Scanner sc = new Scanner(System.in);

    public static String pedirCadena(String mensaje){
        String cadenaTemporal = "";
        while(cadenaTemporal.equals("")){
            System.out.println(mensaje+": ");
            cadenaTemporal = sc.nextLine();
            if (cadenaTemporal.equals("")) {
                System.out.println("Este campo no puede estar vacío intentalo de nuevo");
            }
        }
        return cadenaTemporal;
    }

    public static int pedirEntero(String mensaje){
        while(true){
            System.out.println(mensaje+": ");
            //Manejo de excepciones en caso de que no sea un número
            try {
                int numeroTemporal = Integer.parseInt(sc.nextLine().trim());
                if(numeroTemporal <=0 ){
                    System.out.println("El número debe de ser positivo");
                }else{
                    return numeroTemporal;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida por favor ingresa un numero");
            }
        }
    }

    public static double pedirDecimal(String mensaje){
        while(true){
            System.out.println(mensaje+": ");
            //Manejo de excepciones en caso de que no sea un número
            try {
                double numeroTemporal = Double.parseDouble(sc.nextLine().trim().replace(",","."));
                if (numeroTemporal <= 0) {
                    System.out.println("El numero debe ser positivo");
                }else{
                    return numeroTemporal;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida por favor ingresa un numero");
            }
        }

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