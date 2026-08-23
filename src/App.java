import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);


        System.out.println("Gabarito: ");


        char[] gabarito = new char[8];
        String[] alunos = new String[10];
        int[] notas = new int[10];


        int countAprovados = 0;


        for (int i = 0; i < gabarito.length; i++) {
            char opcaoCorreta = input.nextLine().charAt(0);;
            gabarito[i] = opcaoCorreta;
        }


        for (int i = 1; i <= alunos.length; i++) {
            System.out.println("Número Aluno "+ i + ":");
            String numero = input.nextLine();
            alunos[i-1] = numero;
           
            int notaFinal = 0;
           
            for (int j = 1; j <= gabarito.length; j++) {
                System.out.println("Questão "+ j + ":");
                char resposta = input.nextLine().charAt(0);
                if (resposta == gabarito[j-1]) {
                    notaFinal++;
                }
            }


            notas[i-1] = notaFinal;
        }


        for (int i = 0; i < alunos.length; i++) {
            System.out.println(alunos[i] + " - " + notas[i]);
            if (notas[i] >= 6) countAprovados++;
        }


        double resultado = countAprovados / 10.0;


        System.out.println("Procentagem de Aprovados: " + resultado * 100 + "%");

    }
}
