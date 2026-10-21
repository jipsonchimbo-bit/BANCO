
package ec.edu.espoch.banco.objects;


public class CheckingAccount extends Account {
    protected float overdraft =0.0f;

    public CheckingAccount(float balance, float anualInteres) {
        super(balance, anualInteres);
    }
    
    public float getOverdraft() {
        return overdraft;
    }

    public void setOverdraft(float overdraft) {
        this.overdraft = overdraft;
    }
    
    
    
}
