import java.util.Scanner;

public class TareaDos {

    public static void main(String[] args) {

        Scanner jere=new Scanner(System.in);

        int contador=1;

        while (contador <= 3) {

            System.out.println(" Usuario " + contador);

            System.out.print("Nombre: ");
            String nombre=jere.nextLine();

            System.out.print("Edad: ");
            int edad=jere.nextInt();

            int nota;

            do {
                System.out.print("Calificación: ");
                nota=jere.nextInt();

                if (nota < 0 && nota > 100) {
                    System.out.println("Calificación inválida");
                }

            } while (nota < 0 && nota > 100);

            jere.nextLine();

            if (edad >= 18) {
                System.out.println("Clasificación: Mayor de edad");
            } else {
                System.out.println("Clasificación: Menor de edad");
            }

            if (nota >= 90) {
                System.out.println("Resultado: Excelente");
            } else if (nota >= 80) {
                System.out.println("Resultado: Muy bueno");
            } else if (nota >= 70) {
                System.out.println("Resultado: Bueno");
            } else if (nota >= 60) {
                System.out.println("Resultado: Regular");
            } else {
                System.out.println("Resultado: Reprobado");
            }

            contador++;
        }

        jere.close();
    }
}