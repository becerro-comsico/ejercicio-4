import java.util.Scanner;


public class Main {

public static void main (String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Ingrese nota: ");
    float cantidad_nota = sc.nextFloat();

    if (cantidad_nota < 0.0  || cantidad_nota > 5.0) {
        System.out.println("Nota fuera del rango. ");

    }
    else if (cantidad_nota >= 0.0  && cantidad_nota <= 2.9){
        System.out.println(cantidad_nota + " es una nota baja, ha perdido la meteria.");
    }
    else if (cantidad_nota > 2.95  && cantidad_nota < 4.0){
        System.out.println(cantidad_nota + " REGULAR");
    }
    else if (cantidad_nota > 3.99  && cantidad_nota <= 4.4) {
      System.out.println(cantidad_nota + " BUENA");
    }
    else if (cantidad_nota >= 4.5  && cantidad_nota <= 5.0) {
        System.out.println(cantidad_nota + " EXCELENTE");
    }
    }
}