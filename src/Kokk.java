public class Kokk extends Thread {

    private final String navn;
    private final HamburgerBrett brett;
    private static int teller = 1;


    public Kokk(HamburgerBrett brett, String navn) {
        this.brett = brett;
        this.navn = navn;
    }

    public static synchronized int nesteNr(){
        return teller++;
    }

    @Override
    public void run(){
        try{
            while(true) {
                Thread.sleep((int) (Math.random() * 2000));
                Hamburger hamburger = new Hamburger(nesteNr());
                brett.leggPa(hamburger, navn);
            }
            } catch(InterruptedException e){
                System.out.println( navn + " avslutter.");
            }
        }
    }

