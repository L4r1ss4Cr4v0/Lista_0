import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
      Scanner input = new Scanner(System.in);
        
        System.out.println("Quantidade de elementos no vetor 1: ");
        int n = input.nextInt();
        
        int[] x = new int[n];
        
        for(int i = 0; i < n; i++) {
            int numero = input.nextInt();
            x[i] = numero;
        }
        
        System.out.println("Quantidade de elementos no vetor 2: ");
        n = input.nextInt();
        
        int[] y = new int[n];
        
        for(int i = 0; i < n; i++) {
            int numero = input.nextInt();
            y[i] = numero;
        }
        
        System.out.print("União dos vetores: ");
        
        int tamanho_max = x.length + y.length;
        
        int[] z = new int[tamanho_max];
        
        for(int i = 0; i < x.length; i++) {
            z[i] = x[i];
        }
        
        boolean jaEstaNoConjunto = false;

        for(int i = 0; i < y.length; i++) {
            jaEstaNoConjunto = false;
            for(int j = 0; j < z.length; j++) {
                if (z[j] == y[i]) {
                    jaEstaNoConjunto = true;
                    break;
                }
            }

            if (!jaEstaNoConjunto) z[i+x.length] = y[i];

        }

        for (int elemento : z) {
            if (elemento != 0) {
                System.out.print(elemento + " ");
            }
        }

    }
}
