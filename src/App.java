import java.util.Scanner;

public class App {

    static final String[] MESES = {
        "Janeiro",
        "Fevereiro",
        "Março",
        "Abril",
        "Maio",
        "Junho",
        "Julho",
        "Agosto",
        "Setembro",
        "Outubro",
        "Novembro",
        "Dezembro"
    };

    static void mostrarResultado(){

    }
    public static void main(String[] args) throws Exception {
       Scanner input = new Scanner(System.in);

        float[][] matriz = new float[12][4];

        float totalAno = 0;

        //Preencher matriz
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.format("Mês %d | Semana %d \n", i+1, j+1);
                matriz[i][j] = input.nextInt();
                totalAno += matriz[i][j];
            }
        }
        
        System.out.println("--------------------");

        // O total vendido em cada mes do ano, mostrando o nome do m ˆ es por extenso; ˆ
        for (int i = 0; i < matriz.length; i++) {
            float total = 0;
            for (int j = 0; j < matriz[0].length; j++) {
                total += matriz[i][j];
            }
            System.out.format("Mês %d - %s => R$ %.1f\n", i+1, MESES[i], total);
        }

        System.out.println("--------------------");

        // O total vendido em cada semana durante todo o ano;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.format("Mês %d | Semana %d => R$%.1f \n", i+1, j+1, matriz[i][j]);
            }
        }

        System.out.println("--------------------");

        // O total vendido pela loja no ano.
        System.out.println("Total vendido pela loja no ano: " + totalAno);

    }
}
