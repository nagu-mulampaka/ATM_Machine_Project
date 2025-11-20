package atm;

import java.util.Scanner;

public class AtmMain {
	private static int status;
    public static void main(String args[]) {
    	
    	ATMOperationsImpl impl = new ATMOperationsImpl();
    	
    	Scanner scanner = new Scanner(System.in);
    	int atmNumber = 123456;
    	int atmPin = 123;
    	
    	System.out.println("--- Welcome to ATM Mechine");
    	System.out.print("Enter the ATM Number: ");
    	int enteredAtmNumber = scanner.nextInt();
    	System.out.print("Enter ATM Pin: ");
    	int enteredAtmPin = scanner.nextInt();
    	
    	if(atmNumber == enteredAtmNumber && atmPin == enteredAtmPin) {
    		while(true) {
    		System.out.println(" 1.View Available Balance\n 2.Withdraw Amount\n 3.Deposite Amount\n 4.View Mini Statement\n 5.Exit");
    		System.out.print("Enter the choice: ");
    		int choice = scanner.nextInt();
    		if(choice == 1) {
    			impl.viewBalance();
    		}
    		else if(choice == 2) {
    			System.out.print("Enter the Amount to withdraw: ");
    			double withdarwamount = scanner.nextDouble();
    			impl.withdrawAmount(withdarwamount);
    		}
    		else if(choice == 3) {
    			System.out.print("enter Deposite Amount: ");
    			double depositeAmount = scanner.nextDouble();
    			impl.depositeAmount(depositeAmount);
    		}
    		else if(choice == 4) {
    			impl.viewMiniStatement();
    		}
    		else if(choice == 5) {
    			System.out.println("Kindly take your ATM card. Thank you for banking with us.");
    			System.exit(status);
    		}
    	   }
    	}
    	else {
    		System.out.println("InCorrect ATM Number or Pin");
    	}
    }
}
