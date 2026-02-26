
package logicaproyecto;

import java.util.Scanner;


public class Logicaproyecto 
{
    

   
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);

        // Constantes de usuarios y contraseñas
        final String USUARIO1 = "usuario1";
        final String CONTRASENA1 = "pass123";
        final String USUARIO2 = "usuario2";
        final String CONTRASENA2 = "clave456";

        final int MAX_INTENTOS = 3;
        int intentos = 0;
        boolean accesoConcedido = false;

        // --- LOGIN ---
        System.out.println("--- INICIO DE SESION ---");

        while (intentos < MAX_INTENTOS) 
        {
            System.out.print("Ingrese usuario: ");
            String usuarioIngresado = scanner.nextLine();

            System.out.print("Ingrese contraseña: ");
            String contrasenaIngresada = scanner.nextLine();

            if ((usuarioIngresado.equals(USUARIO1) && contrasenaIngresada.equals(CONTRASENA1)) ||
                (usuarioIngresado.equals(USUARIO2) && contrasenaIngresada.equals(CONTRASENA2))) 
            {
                accesoConcedido = true;
                break; // salir del bucle si las credenciales son correctas
            } else 
            {
                intentos++;
                System.out.println("Credenciales incorrectas. Intento " + intentos + " de " + MAX_INTENTOS);
            }
        }

        // --- MENÚ ---
            if (accesoConcedido) 
            {
            System.out.println("\nAcceso concedido. ¡Bienvenido!");

            int opcion = 0;
            boolean salir = false;

                do 
                {
                System.out.println("\n--- MENU PRINCIPAL ---");
                System.out.println("1. Ejercicios");
                System.out.println("2. Tren superior");
                System.out.println("3. Tren inferior");
                System.out.println("4. Progreso");
                System.out.println("5. Perfil");
                System.out.println("6. Salir");
                System.out.print("Seleccione una opcion: ");

                if (scanner.hasNextInt()) 
                {
                    opcion = scanner.nextInt();
                    scanner.nextLine(); // limpiar el buffer

                    switch (opcion) 
                    {
                        case 1:
                            System.out.println("Has seleccionado: Ejercicios.");
                            break;
                        case 2:
                            System.out.println("Has seleccionado: Tren superior.");
                            break;
                        case 3:
                            System.out.println("Has seleccionado: Tren inferior.");
                            break;
                        case 4:
                            System.out.println("Has seleccionado: Progreso.");
                            break;
                        case 5:
                            System.out.println("Has seleccionado: Perfil.");
                            break;
                        case 6:
                            System.out.println("Gracias por usar la aplicación. ¡Hasta pronto!");
                            salir = true;
                            break;
                        default:
                            System.out.println("Opción no válida. Ingrese un número del 1 al 6.");
                    }
                } 
                else 
                {
                    System.out.println("Entrada no válida. Debe ingresar un número.");
                    scanner.nextLine(); // limpiar entrada inválida
                }

                } 
                    while 
                        
                    (!salir);

            } 
            else 
            {
            System.out.println("\nHa superado el límite de intentos. El programa terminará.");
            }

        scanner.close();
    }
   
}
    

