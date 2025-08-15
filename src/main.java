import java.util.Scanner;

public class main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){

        boolean rodando = true;
        double credito = 0;
        int escolha;
        double deposito;

        while(rodando){
            System.out.println("==============");
            System.out.println("Banco Soncine");
            System.out.println("==============");
            System.out.println("1. Ver crédito");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Sair");
            System.out.println("==============");

            System.out.print("Sua escolha (1-4): ");
            escolha = scanner.nextInt();

            switch (escolha){
                case 1 -> verCredito(credito);
                case 2 -> credito += Depositar();
                case 3 -> credito -= Sacar(credito);
                case 4 -> rodando = false;
                default -> System.out.println("Escolha invalida!");
            }
        }
        scanner.close();
    }

    static void verCredito(double credito){
        System.out.println("======================");
        System.out.printf("Seu crédito: R$ %.2f\n", credito);
    }
    static double Depositar(){
        double deposito;

        System.out.println("======================");
        System.out.println("Quanto quer depositar? ");

        deposito = scanner.nextDouble();

        if(deposito < 0){
            System.out.println("O valor não pode ser negativo");
            return 0;
        }
        else{
            return deposito;
        }
    }
    static double Sacar(double credito){
        double saque;
        System.out.println("====================");
        System.out.println("Quanto quer sacar ? ");
        saque = scanner.nextDouble();
        if(saque < 0){
            System.out.println("O valor não pode ser negativo");
            return 0;
        } else if (saque > credito) {
            System.out.println("O saque não foi possivel, crédito insuficiente");
            return 0;
        }
        else {
            return saque;
        }
    }
}
