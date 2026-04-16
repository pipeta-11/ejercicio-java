import java.util.Scanner;

public class MiPrograma
{
    public static void main (String[] args) 
    {
        System.out.println("¡Hola, detective!");
        
        Scanner teclado = new Scanner(System.in);
        System.out.print("¿Cuál es tu nombre?: ");
        String nombre = teclado.nextLine();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Bienvenido, " + nombre);
        System.out.println("Los sospechosos son");
        System.out.println("1. Victoria Mendoza");
        System.out.println("2. Aurelio Vasquez");
        System.out.println("3. Simon Quiroga");
        System.out.println("4. Bruno");
        
        System.out.print("¿Cuantas pistas encontraste? ");
        int pistas = sc.nextInt();
        
        if (pistas >= 5)
        { 
        System.out.println("Eres un detective experto");
        System.out.println("Puedes resolver el caso.");
        }
        else if (pistas >= 3)
        {
         System.out.println("Buen trabajo detective.");
         System.out.println("Necesitas unas pistas mas.");
        }
        else if (pistas >= 1)
        {
          System.out.println("Vas por buen camino...");
          System.out.println("Sigue investigando.");
        }
        else if (pistas == 0)
        {
          System.out.println("No has encontrado nada");
          System.out.println("Revisa la escena del crimen");
          
          System.out.print("Cual es tu edad?");
          int edad = sc.nextInt();
          
          if (edad <= 12);
          {
              System.out.println("Eres muy joven para ser detective");
          }
          else if (edad >= 12 && edad <= 17)
          {
              System.out.println("Puedes ser un detective junior");
          }
          else if (edad >= 17 &&  edad <= 59)
          {
              System.out.println("Biemvenid@ al grupo de detectives");
          }
          else if (edad >= 60)
          {
              System.out.println("Eres un detective experimentado");
          }
        }
    }
    
}
