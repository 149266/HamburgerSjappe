import java.util.LinkedList;
import java.util.List;

public class HamburgerBrett {


    private final List<Hamburger> brett = new LinkedList<>();
    private final int kapasitet;

    public HamburgerBrett(int kapasitet){
        this.kapasitet = kapasitet;
    }

    public synchronized void leggPa(Hamburger hamburger, String kokkNavn) throws InterruptedException {

        while (brett.size() >= kapasitet) {
            System.out.println("Kokk " + kokkNavn + " klar med hambuger, men brett er fult");
            wait();
        }

        brett.add(hamburger);
        System.out.println(kokkNavn + " legger på hamburger" + hamburger + ". Brett " + brett);
        notifyAll();
    }

    public synchronized Hamburger taAv(String servitorNavn) throws InterruptedException {
        while (brett.isEmpty()) {
            System.out.println("Servitør " + servitorNavn + " er for neste servering.");
            wait();
        }

        Hamburger hamburger = brett.remove(0);

        System.out.println("Servitør " + servitorNavn + " serverer burger.");
        notifyAll();
        return hamburger;
        }
}

