import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.println("Quantidade de alunos na turma de Progração Modular: ");
        int n = input.nextInt();

        int[] progMod = new int[n];
        
        for(int i = 0; i < n; i++){
            int matricula = input.nextInt();
            progMod[i] = matricula;
        }

        System.out.println("Quantidade de alunos na turma de Calculo I: ");
        n = input.nextInt();

        int[] calculo = new int[n];
        
        for(int i = 0; i < n; i++){
            int matricula = input.nextInt();
            calculo[i] = matricula;
        }

        System.out.println("Alunos em Calculo I e Programação Modular");

        for(int i = 0; i < progMod.length; i++){
            for(int j = 0; j < calculo.length; j++){
                if(progMod[i] == calculo[j]){
                    System.out.println(progMod[i]);
                }
            }
        }
    }
}
