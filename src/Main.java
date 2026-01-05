import java.util.Scanner;

public class Main {
    public static void main(String[]args) {

        System.out.println("Mi primero programa en Java");

        Scanner teclado = new Scanner(System.in);

        //Pedir datos del alumno//
        System.out.println("Ingrese el nombre del alumno");
        String nombre = teclado.nextLine();

        //Pedir tres calificaciones//
        System.out.println("Ingresar la clasificación de deber");
        Double tarea = teclado.nextDouble();

        System.out.println("Ingresar la clasificación de evaluación");
        Double evaluacion = teclado.nextDouble();

        System.out.println("Ingresar la clasificación de proyecto");
        Double proyecto = teclado.nextDouble();

        //CALCULAR PROMEDIO
        Double promedio =(tarea+evaluacion+proyecto)/3;
        System.out.println("El alumno" +nombre+"tiene un promedio de " +promedio);
    }


}
