import java.util.Scanner;

public class burbujas
{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Ingresa la cantidad de numeros a leer");
        int [] arr = new int[sc.nextInt()];
        for (int i= 0; i < arr.length; i++){
            System.out.println("ingresa el numero "+ (i+1) + ":");
            arr [i]= sc.nextInt();
        }

        int aux = 0;

        System.out.println("Arreglo original:");
        for (int i= 0; i < arr.length; i++){
            System.out.println(arr[i]);

       }
        System.out.println();
        for (int i= 0; i< arr.length; i++){
            for (int y= i+1; y< arr.length; y++){
                if (arr[y]<arr[i]){
                    aux = arr[i];
                    arr[i]=arr[y];
                    arr[y]= aux;
                }
            }
        }
        System.out.println("\nArreglo ordenado: ");
        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
        System.out.println();
    }
}
