
package ec.edu.espoch.banco.implement;

import ec.edu.espoch.banco.objects.Account;

public class Accounts {

    public boolean deposit(Account account, float value) {
        float aux = account.getBalance() + value;
        account.setBalance(aux);
        return true;
    }

    public boolean withdraw( float value, Account account) {
        boolean res = false;
        if (value <= account.getBalance()){
        float aux = account.getBalance() - value;
        account.setBalance(aux);
        res = true;    
    }
        return res;
    }

    private float calculateMontthlyInterest(Account account) {
        return account.getAnualInteres()/12;
        
        
    }

    public boolean montthlyStatement(Account account) {
        float montthlyInterest = calculateMontthlyInterest(account);
        float interesValue = (account.getMonthlyFee())*montthlyInterest;
        float newBalance = account.getBalance()-account.getMonthlyFee()-interesValue;
        account.setBalance(newBalance);
        
        return false;
    }

    public String show(Account account) {
        return  "Account{" + "balance=" + account.getBalance() + 
                ", numberDeposits=" + account.getNumberDeposits() +
                ", numberWithdrawals=" + account.getNumberWithdrawals()+
                ", monthyFee=" + account.getAnualInteres() + 
                ", annualInterest=" + account.getMonthlyFee() + '}';
    }   
    
} 