package ec.edu.espoch.banco.interfaces;

public interface DaoCheckingAccounts {

    public float deposit(float value);

    public float withdraw(float value);

    public float calculateMontthlyInterest();

    public String show();

}
