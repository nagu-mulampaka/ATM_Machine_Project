package atm;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ATMOperationsImpl implements ATMOperationsInterface {
	
	Atm atmObj = new Atm();
	Map<Double, String> miniStat = new HashMap<>();

	public void viewBalance() {
		System.out.println("Available Balance: " + atmObj.getBalance());
	}

	public void withdrawAmount(double withdrawAmount) {
        if(withdrawAmount%500 == 0) {
        	if(withdrawAmount <= atmObj.getBalance()) {
        		System.out.println("Please Collect the Cash: " + withdrawAmount);
        		atmObj.setBalance(atmObj.getBalance() - withdrawAmount);
        		miniStat.put(withdrawAmount, "Amount Withdraw");
        		viewBalance();
        	}
        	else {
        		System.out.println("Insufficient Balance");
        	}
        }
        else {
        	System.out.println("Enter the amount in terms of 500");
        }
	}

	public void depositeAmount(double depositeAmount) {
        System.out.println("Deposited Amount is: " + depositeAmount);
        atmObj.setBalance(atmObj.getBalance() + depositeAmount);
        miniStat.put(depositeAmount, "Deposited Successfully...");
        viewBalance();
	}

	public void viewMiniStatement() {
        Set<Double> set = miniStat.keySet();
        for(Double d : set) {
        	System.out.println(d + " " + miniStat.get(d));
        }
	}

}
