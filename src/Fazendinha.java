import java.util.Scanner;

public class Fazendinha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;
        do{
            System.out.println("--- Bem-Vindo a Fazendinha ---");
            System.out.println("Quer ouvir o som de qual animal");
            System.out.println("\n1 - Cachorro");
            System.out.println("2 - Gato");
            System.out.println("3 - Vaca");
            System.out.println("4 - Sair");
            opcao = scanner.nextInt();
            switch (opcao){
                case 1:
                    Cachorro cachorro = new Cachorro();
                    cachorro.emtirSom();
                    break;
                case 2:
                    Gato gato = new Gato();
                    gato.emtirSom();
                    break;
                case 3:
                    Vaca vaca = new Vaca();
                    vaca.emtirSom();
                    break;
                case 4:
                    System.out.println("Saindo...");
                    break;
            }
        }while (opcao != 4);

        scanner.close();
    }
}