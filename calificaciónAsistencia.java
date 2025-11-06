import java.util.Scanner;

public class calificaciónAsistencia 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        int cantidadEstudiantes;
        double calificación, asistencia;
        String nombreEstudiante;

        System.out.print("¿A cuántos estudiantes desea evaluarle la asistencia?: ");
        cantidadEstudiantes = sc.nextInt();
        sc.nextLine(); 

        for (int i = 1; i <= cantidadEstudiantes; i++) 
        {
            System.out.println("\nEstudiante " + i + ":");

            System.out.print("Ingrese el nombre del estudiante que desea evaluar: ");
            nombreEstudiante = sc.nextLine();

            System.out.print("Ingrese su calificación: ");
            calificación = sc.nextDouble();

            System.out.print("Ingrese su porcentaje de asistencia: ");
            asistencia = sc.nextDouble();
            sc.nextLine();

            if (asistencia >= 80 && calificación >= 3) 
            {
                System.out.println(nombreEstudiante + " Aprobó.");
            } 
            else 
            {
                System.out.println(nombreEstudiante + " Reprobó.");
            }
        }
        
    }
}
