import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Scanner sc = new Scanner(System.in);
        Ejercicios ej = new Ejercicios();
        System.out.println("Elija una opcion");
        System.out.println("1. Verificador Par/Impar");
        System.out.println("2. Numero primo");
        System.out.println("3. Adivinanza de numero");
        System.out.println("4. ");
        System.out.println("5. Conversor de temperaturas");
        int opc = sc.nextInt();
        switch (opc) {
            case 1:
                System.out.println("Verificador Par/impar");
                ej.ParImpar();
                break;
            case 2:
                System.out.println("Numero Primo");
                ej.Primo();
                break;
            case 3:
                System.out.println("Adivinanza de numero");
                ej.Adivinana();
                break;
            case 4:
                Ejercicio_4.ListarTareas();
                break;

            case 5:
                System.out.println("Conversor de temperatura");
                ej.Conversor();
                break;
        }


    }


    }

