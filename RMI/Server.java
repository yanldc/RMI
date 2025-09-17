import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            RemoteControlImpl remoteControl = new RemoteControlImpl();
            Registry registry;
            try {
                registry = LocateRegistry.getRegistry(1099);
                registry.list();
            } catch (Exception e) {
                registry = LocateRegistry.createRegistry(1099);
            }
            registry.rebind("RemoteControl", remoteControl);
            System.out.println("Servidor RMI iniciado na porta 1099");
            System.out.println("Aguardando conexões...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}