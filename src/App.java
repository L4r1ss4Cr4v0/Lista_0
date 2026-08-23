import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
         Scanner input = new Scanner(System.in);


        System.out.println("Idade: ");
        int idade = input.nextInt();
        int menorIdade = 0;
        int maiorIdade = -1;
        int countEspecifico = 0;
       
        while (idade > 0) {
            input.nextLine();
            System.out.println("Sexo: ");
            String sexo = input.nextLine();
            System.out.println("Cor dos Olhos: ");
            String corOlhos = input.nextLine();
            System.out.println("Cor dos Cabelos: ");
            String corCabelo = input.nextLine();
           
            if (maiorIdade == -1) {
                menorIdade = idade;
                maiorIdade = idade;
            } else if (maiorIdade < idade){
                maiorIdade = idade;
            } else if (menorIdade > idade){
                menorIdade = idade;
            }


            if(sexo.equals("feminino") && idade >=18 && idade <=35 && corOlhos.equals("verde") && corCabelo.equals("loiro")){
                countEspecifico++;
            }


            System.out.println("Idade: ");
            idade = input.nextInt();
    }


        System.out.println("Maior idade: " + (maiorIdade == -1 ? "Não tem" : maiorIdade));
        System.out.println("Menor idade: " + (menorIdade == 0 ? "Não tem" : menorIdade));
        System.out.println("Caso específico: " + countEspecifico);
    }
}
