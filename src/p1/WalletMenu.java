package p1;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class WalletMenu{
    
	private static boolean verifyPin(Wallet wallet, Scanner sc){
        	System.out.print("Enter PIN: ");
        	return wallet.verifyPin(sc.nextLine());
    	}


   	public void show(PayMate user){
        	Scanner sc = new Scanner(System.in);
        	Wallet wallet = user.getWallet();
        	NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

        	boolean back = false;
        	while (!back) {
            		System.out.println("\n--- Wallet Menu ---");
            		System.out.println("1. Add Money");
            		System.out.println("2. Show Balance");
            		System.out.println("3. Show Transaction History");
            		System.out.println("4. Change PIN");
            		System.out.println("0. Exit to Home");
            		System.out.print("Enter your choice: ");

            		int ch = sc.nextInt();
            		sc.nextLine();

            		switch (ch){
                		case 1:
                    			System.out.print("Enter amount to add: Rs ");
                    			double amt = sc.nextDouble();
                    			sc.nextLine();
                    			String details = "Money added";
                    			wallet.addMoney(amt, details);
					System.out.println("Money Added Sucessfully");
                    			break;
                		case 2:
                    			if (verifyPin(wallet, sc)){
                        			System.out.println("Balance: " + currencyFormat.format(wallet.getBalance()));
                    			}
					else{
						System.out.println("Invalid Pin");
					}
                    			break;
                		case 3:
                    			if (verifyPin(wallet, sc)){
                        			List<Transaction> history = wallet.getTransactionHistory();
                        			history.forEach(System.out::println);
                    			}
					else{
						System.out.println("Invalid Pin");
					}
                    			break;
                		case 4:
                    			System.out.print("Enter current PIN: ");
                    			String oldPin = sc.nextLine();
                    			System.out.print("Enter new PIN: ");
                    			String newPin = sc.nextLine();
                    			wallet.changePin(oldPin, newPin);
                    			break;
                		case 0:
                    			back = true;
                    			break;
                		default:
                    			System.out.println("Invalid option");
            		}
		}
    	}
}