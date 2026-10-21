
package ec.edu.espoch.banco.implement;

import ec.edu.espoch.banco.interfaces.DaoSavingsAccounts;


public class SavingsAccounts extends  Accounts implements DaoSavingsAccounts {
    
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
        
     
    
}
