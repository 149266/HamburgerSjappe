public class Hamburger {

    private final int hamburgerID;

    public Hamburger(int hamburgerID) {
        this.hamburgerID = hamburgerID;
    }

    public int getHamburgerID() {
        return hamburgerID;
    }

    @Override
    public String toString() {
        return "◖" + hamburgerID + "◗";
    }
}
