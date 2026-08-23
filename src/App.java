import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
       Scanner input = new Scanner(System.in);
       int x = input.nextInt();
       int y = input.nextInt();
       int z = input.nextInt();
       int[] lista = {x,y,z};
       
       int maior = z;
       int menor = x+y+z;
       
       for(int i = 0; i < lista.length; i++) {
           if(lista[i] > maior){
               maior = lista[i];
           }
           if(lista[i] < menor){
               menor = lista[i];
           }
       }

        System.out.println("Maior número: "+ maior);
        System.out.println("Menor número: "+ menor);

       
       if(x>y && x<z){
           System.out.println(x + " está no intervalo");
       }else{
           System.out.println(x + " não está no intervalo");
       }
       
       if(x % y == 0){
           System.out.println(x + " é divisível por " + y);
       }else{
           System.out.println(x + " não é divisível por " + y);
       }
       
       if(x % z == 0){
           System.out.println(x + " é divisível por " + z);
       }else{
           System.out.println(x + " não é divisível por " + z);
       }
    }
}
