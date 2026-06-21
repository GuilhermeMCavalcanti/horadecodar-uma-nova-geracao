import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Bem-vindo ao Simulador de Animal de Estimação Virtual!");

        System.out.println("Digite o nome do seu animal de estimação:");
        String nomePet = entrada.nextLine();

        Bicho pet = new Bicho(nomePet); // Cria um novo animal de estimação com o nome fornecido

        boolean continuar = true;

        while (continuar) {
            System.out.println("\nEscolha uma ação:");
            System.out.println("1. Alimentar " + pet.getNome());
            System.out.println("2. Brincar com " + pet.getNome());
            System.out.println("3. Descansar");
            System.out.println("4. Verificar o status de " + pet.getNome());
            System.out.println("5. Sair");

            int escolha = entrada.nextInt();

            switch (escolha) {
                case 1:
                    pet.alimentar();
                    break;
                case 2:
                    pet.brincar();
                    break;
                case 3:
                    pet.descansar();
                    break;
                case 4:
                    pet.verificarStatus();
                    break;
                case 5:
                    System.out.println("Saindo do Simulador de Animal de Estimação Virtual. Adeus!");
                    continuar = false;
                    continue;
                default:
                    System.out.println("Escolha inválida. Tente novamente.");
                    continue;
            }

            pet.passarTempo(); // Simula o tempo que passa após cada ação

            if (pet.getNivelDeFome() >= 100) {
                System.out.println("\n" + pet.getNome() + " morreu de fome!");
                continuar = false;
            } else if (pet.getNivelCansaco() >= 100) {
                System.out.println("\n" + pet.getNome() + " ficou exausto!");
                continuar = false;
            } else if (pet.getNivelFelicidade() <= 0) {
                System.out.println("\n" + pet.getNome() + " ficou triste demais e desistiu.......");
                continuar = false;
            } else if (pet.getIdade() >= 50) {
                // Checa a condição de vitória
                System.out.println("\nParabéns! " + pet.getNome() + " chegou nos 50 aninhos!!!");
                continuar = false;
            }
        }

        entrada.close();
    }
}