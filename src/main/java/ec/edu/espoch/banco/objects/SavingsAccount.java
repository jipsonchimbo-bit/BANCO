package ec.edu.espoch.banco.objects;

public class SavingsAccount extends Account {
    private boolean state;

    public SavingsAccount(boolean state, float balance, float anualInteres) {
        super(balance, anualInteres);
        this.state = state;
    }

    public boolean isState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }
    
    
    
}
