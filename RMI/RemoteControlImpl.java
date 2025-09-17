import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class RemoteControlImpl extends UnicastRemoteObject implements RemoteControl {
    private boolean ligado;
    private int volume;
    private int canal;

    public RemoteControlImpl() throws RemoteException {
        super();
        this.ligado = false;
        this.volume = 10;
        this.canal = 1;
    }

    @Override
    public void ligar() throws RemoteException {
        if (!ligado) {
            ligado = true;
            System.out.println("TV ligada.");
        } else {
            System.out.println("A TV já está ligada.");
        }
    }

    @Override
    public void desligar() throws RemoteException {
        if (ligado) {
            ligado = false;
            System.out.println("TV desligada.");
        } else {
            System.out.println("A TV já está desligada.");
        }
    }

    @Override
    public void aumentarVolume() throws RemoteException {
        if (ligado) {
            volume++;
            System.out.println("Volume aumentado: " + volume);
        } else {
            System.out.println("A TV está desligada.");
        }
    }

    @Override
    public void diminuirVolume() throws RemoteException {
        if (ligado) {
            volume--;
            System.out.println("Volume diminuído: " + volume);
        } else {
            System.out.println("A TV está desligada.");
        }
    }

    @Override
    public void trocarCanal(int canal) throws RemoteException {
        if (ligado) {
            this.canal = canal;
            System.out.println("Canal trocado para: " + canal);
        } else {
            System.out.println("A TV está desligada.");
        }
    }
}
