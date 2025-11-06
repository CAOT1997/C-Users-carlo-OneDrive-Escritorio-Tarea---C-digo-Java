import java.util.Scanner;

public class NúmeroPerfectoImperfecto 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese un número: ");
        int número = sc.nextInt();
        
        int sumaDivisores = 0;
        
        int i = 1;
        while (i < número) 
        {
            if (número % i == 0) 
            {
                sumaDivisores += i;
            }
            i++;
        }
        
        if (sumaDivisores == número) 
        {
            System.out.println(número + " ES un número perfecto.");
        } 
        else 
        {
            System.out.println(número + " Es un número imperfecto.");
        }
    }
}

