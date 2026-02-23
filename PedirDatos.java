import java.util.Scanner;
public class PedirDatos{
    private static final Scanner sc = new Scanner(System.in);

    public static String pedirCadena(String mensaje){
        while(true){
            System.out.println(mensaje+": ");
            String cadenaTemporal = sc.nextLine().trim();
            if (!cadenaTemporal.isEmpty()) {
                return cadenaTemporal;
            }
            System.out.println("Error el campo no puede estar vacío");
        }
    }
    
    public static int pedirEntero(String mensaje){
        return pedirEntero(mensaje,1,Integer.MAX_VALUE);
    }

    public static int pedirEntero(String mensaje,int min, int max){
        while(true){
            System.out.println(mensaje+": ");
            //Manejo de excepciones en caso de que no sea un número
            try {
                int numeroTemporal = Integer.parseInt(sc.nextLine().trim());
                if(numeroTemporal >= min && numeroTemporal <= max ){
                    return numeroTemporal;
                }else{
                    System.out.println("El número debe de ser positivo");
                }
                System.out.println("Error: el número debe estar entre "+min+" y "+max);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida por favor ingresa un numero");
            }
        }
    }

    public static double pedirDecimal(String mensaje){
        return pedirDecimal(mensaje, 0.01, Double.MAX_VALUE);
    }

    public static double pedirDecimal(String mensaje, double min, double max){
        while(true){
            System.out.println(mensaje+": ");
            //Manejo de excepciones en caso de que no sea un número
            try {
                double numeroTemporal = Double.parseDouble(sc.nextLine().trim().replace(",","."));
                if (numeroTemporal >= min && numeroTemporal <= max) {
                    return numeroTemporal;
                }
                    System.out.println("Error: el número debe estar entre "+min+" y "+max);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida por favor ingresa un numero");
            }
        }

    }

    public static void main(String[] args) {

        String nombre = pedirCadena("Ingresa tu nombre");
        int edad = pedirEntero("Ingresa tu edad",1,120);
        double peso = pedirDecimal("Ingresa tu peso",1,200);
        sc.close();

        System.out.println("Tu nombre es "+nombre);
        System.out.println("Tu edad es "+edad);
        System.out.println("Tu peso es "+peso);

    }
}