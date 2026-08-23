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

    static int acharMes(String valor) {
        for (int i = 0; i < MESES.length; i++) {
            if (MESES[i].equals(valor)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) throws Exception {
       Scanner input = new Scanner(System.in);


        float[] temperaturas = new float[12];


        for (int i = 1; i <= MESES.length; i++) {
            System.out.println(i + " - " + MESES[i-1] + ": ");
            temperaturas[i-1] = input.nextFloat();
        }


        float maiorTemp = temperaturas[0];
        float menorTemp = temperaturas[0];
        String maiorMes = MESES[0];
        String menorMes = MESES[0];


        for (int i = 0; i < temperaturas.length; i++) {
            if (maiorTemp < temperaturas[i]) {
                maiorTemp = temperaturas[i];
                maiorMes = MESES[i];
            } else if (menorTemp > temperaturas[i]){
                menorTemp = temperaturas[i];
                menorMes = MESES[i];
            }
        }


        System.out.format(
            "Maior temperatura: %.1f (Mês %d - %s)%n",
            maiorTemp,
            acharMes(maiorMes) + 1,
            maiorMes
        );
        System.out.format("Menor temperatura: %1.f (Mês %d - %s)", menorTemp, acharMes(menorMes) + 1, menorMes);

    }
}
