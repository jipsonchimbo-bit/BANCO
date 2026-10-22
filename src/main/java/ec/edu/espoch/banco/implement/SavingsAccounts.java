package ec.edu.espoch.banco.implement;

import ec.edu.espoch.banco.interfaces.DaoSavingsAccounts;
import ec.edu.espoch.banco.objects.SavingsAccount;

public class SavingsAccounts extends Accounts implements DaoSavingsAccounts {

    @Override
    public float deposit(float value) {
        return 0.0f;
    }

    @Override
    public float withdraw(float value) {
        return 0.0f;
    }

    @Override
    public float calculateMontthlyInterest() {
        return 0.0f;
    }

    @Override
    public String show() {
        return "";
    }

    public boolean siActive(SavingsAccount savingsAccount) {
        if (savingsAccount.getBalance() <= 10000) {
            savingsAccount.setState(false);
        } else {
            savingsAccount.setState(true);
        }
        return savingsAccount.isState();
    }
}
