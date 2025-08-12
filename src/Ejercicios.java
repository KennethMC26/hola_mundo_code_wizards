import java.util.Random;
import java.util.Scanner;

public class Ejercicios {
    public void ParImpar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero");
        int numero = sc.nextInt();
        if (numero % 2 == 0) {
            System.out.println("El numero es par");
        } else if (numero % 2 == 1) {
            System.out.println("El numero es impar");
        }
    }

    public void Primo(){
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese un numero");
        int num = sc.nextInt();
        boolean primo = true;
        if (num <= 1){
            primo = false;
        }else {
            for (int i = 2; i <= Math.sqrt(num); i++){
                if (num % i == 0) {
                    primo = false;
                }
        }
    }
        if (primo){
            System.out.println("El numero "+ num + " es primo ");
        }else{
            System.out.println("El numero "+ num + " no es primo ");
        }
}

    public void Adivinana(){
        Scanner sc = new Scanner(System.in);
        Random rn = new Random();
        int num1 = rn.nextInt(10+1);
        System.out.println("Elije un  numero entre 1 y 10");
        int num2 = sc.nextInt();

        if (num1 == num2){
            System.out.println("Has adivinado el numero, era el " + num1);
        } else{
            System.out.println("Has fallado, el numero era el "+ num1);
        }
    }

    public void Conversor(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresar los grados F que desea convertir");
        int temp = sc.nextInt();
        int ntemp = (temp - 32)*5/9;
        System.out.println("La temperatura es de: " + ntemp + "℃");
    }




}