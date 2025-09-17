import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("10.40.142.61", 1099);
            RemoteControl remote = (RemoteControl) registry.lookup("RemoteControl");

            Scanner sc = new Scanner(System.in);
            int opcao;

            do {
                System.out.println("\n--- Controle Remoto ---");
                System.out.println("1 - Ligar TV");
                System.out.println("2 - Desligar TV");
                System.out.println("3 - Aumentar Volume");
                System.out.println("4 - Diminuir Volume");
                System.out.println("5 - Trocar Canal");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");
                opcao = sc.nextInt();

                switch (opcao) {
                    case 1 -> remote.ligar();
                    case 2 -> remote.desligar();
                    case 3 -> remote.aumentarVolume();
                    case 4 -> remote.diminuirVolume();
                    case 5 -> {
                        System.out.print("Digite o número do canal: ");
                        int canal = sc.nextInt();
                        remote.trocarCanal(canal);
                    }
                    case 0 -> System.out.println("Encerrando cliente...");
                    default -> System.out.println("Opção inválida.");
                }
            } while (opcao != 0);

            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
