import java.util.Scanner;

public class App {
    

    public static void main(String[] args) throws Exception {
 Scanner input = new Scanner(System.in);
       
        float[] precos = new float[10];
        int[] qnts = new int[10];
       
        for (int i = 0; i < precos.length; i++) {
            System.out.format("Preço objeto %d\n", i+1);
            precos[i] = input.nextFloat();
        }


        int indiceMaisVendido = -1;
        int maiorQuantidade = 0;
       
        for (int i = 0; i < qnts.length; i++) {
            System.out.format("Quantidade objeto %d\n", i+1);
           
            int qnt = input.nextInt();


            if (maiorQuantidade < qnt){
                maiorQuantidade = qnt;
                indiceMaisVendido = i;
            }  


            qnts[i] = qnt;
        }


        float valorTotal = 0;


        System.out.println("Quantidade - Preço unitário - Total");


        for (int i = 0; i < qnts.length; i++) {
            System.out.format("%d - %.1f - %.1f\n", qnts[i], precos[i], qnts[i]*precos[i]);


            valorTotal += qnts[i] * precos[i];
        }


        System.out.println("Total Vendido: " + valorTotal);


        double comissao = valorTotal * 0.05;


        System.out.println("Comissão: " + comissao);
       
        System.out.format("Objeto mais vendido: R$ %.1f, posição %d no vetor", precos[indiceMaisVendido], indiceMaisVendido);

    }
}
