
package ec.edu.espoch.banco.implement;

import ec.edu.espoch.banco.interfaces.DaoCheckingAccounts;

public class CheckingAccounts extends Accounts implements DaoCheckingAccounts {
    
        @Override
        public float deposit(float value) {
        return 0.0f;
    }

        @Override
    public float withdraw(float value) {
        return 0.0f;
    }

        @Override
     public float montthlyStatement() {
        return 0.0f;
    }


        @Override
    public String show() {
        return "";
    }
        
     
    
}
