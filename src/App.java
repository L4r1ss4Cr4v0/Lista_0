import java.util.Scanner;

public class App {

    static void mostrarResultado(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) 
            if (vetor[i] != 0) {
                System.out.format("Número %d na posição %d \n", vetor[i], i+1);
            }{
        }
    }

    public static void main(String[] args) throws Exception {
       Scanner input = new Scanner(System.in);

       int[] pares = new int[6], impares = new int[6], todos = new int[6];

       int somaPares = 0, countImpares = 0;

       for (int j = 0; j < todos.length; j++) {

            int digito = input.nextInt(); 

           todos[j] = digito;

           if (digito % 2 == 0){
            pares[j] = digito;
            somaPares += digito;
        }
        else{
            impares[j] = digito; 
            countImpares++;
        }
       }

        System.out.println("RELATÓRIO");

        System.out.println("Os números pares sâo: ");
        mostrarResultado(pares);
        System.out.println("Soma dos pares = " + somaPares);

        System.out.println("Os números impares sâo: ");
        mostrarResultado(impares);
        System.out.println("Quantidade de ímpares = " + countImpares);

    }
}
