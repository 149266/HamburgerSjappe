public class Servitor extends Thread {

    private final String navn;
    private final HamburgerBrett brett;

    public Servitor(HamburgerBrett brett, String navn) {
        this.brett = brett;
        this.navn = navn;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep((int) (Math.random() * 2000));
                brett.taAv(navn);
            }
        } catch (InterruptedException e) {
            System.out.println(navn + " avslutter.");
        }
    }
}

