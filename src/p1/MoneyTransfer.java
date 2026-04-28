package p1;

import java.util.Scanner;

public class MoneyTransfer{

	public boolean accountno_Validation(String s){
		int n = s.length();
		if(!(n == 14 || n == 17)){
			return false;
		}
		for(int i=0;i<s.length();i++){
			char ch = s.charAt(i);
			if(n == 14){
				if(!(ch >='0' && ch<='9')){
					return false;
				}
			}
			else{
				if(i==4 || i==9 || i==14){
		                	if(ch != ' '){
		                    		return false;
		                	}
		            	}
		            	else if(!(ch>='0' && ch<='9')){
		                	return false;
		            	}	
			}
		}
		return true;
	}

	public boolean valid(String s){
		if(!(s.length() == 3)){
			return false;
		}
		for(int i=0;i<s.length();i++){
			char ch = s.charAt(i);
			if(!(ch>='a' && ch<='z')){
				return false;
			}
		}
		return true;
	}

	public boolean ifscValidation(String s){
		int n = s.length();
		if(n != 11){
			return false;
		}
		
		for(int i=0;i<n;i++){
			char ch = s.charAt(i);
			if(i<=3){
				if(!(ch>='A' && ch<='Z')){
					return false;
				}
			}
			else{
				if(!(ch>='0' && ch<='9')){
					return false;
				}			
			}
		}
		return true;
	}

	public boolean upiValidation(String s, MoneyTransfer obj, Registration reg){
		if(!s.contains("@")){
			return false;
		}
		else{
			int k = s.indexOf('@');
			String s1 = s.substring(0,k);
			if(!(reg.phoneValidation(s1))){
				return false;
			}
			String s2 = s.substring(k+1);
			if(!obj.valid(s2)){
				return false;
			}
		}
		return true;
	}

	public void transfer(PayMate user){
        	Scanner sc = new Scanner(System.in);
		MoneyTransfer obj = new MoneyTransfer();
		Registration reg = new Registration();
        	while(true){
            		System.out.println("\n--- Money Transfer ---");
            		System.out.println("1. Bank Transfer");
            		System.out.println("2. UPI");
            		System.out.println("3. Phone Number");
            		System.out.println("0. Exit to Home");
            		System.out.print("Select option: ");
            		int choice = sc.nextInt();
            		sc.nextLine(); 
            		if (choice == 0) 
				return;



            		String recipient = "", method = "";

            		switch (choice){
                		case 1:
					boolean b = false;
                    			System.out.print("Enter Receiver's Name: ");
                    			recipient = sc.nextLine();
					while(!b){
                    				System.out.print("Enter Account Number (14-digits or 17-digits): ");
						String az = sc.nextLine();
                    				if(obj.accountno_Validation(az)){
							recipient = recipient +" "+ az;
							b = true;
						}
						else{
							System.out.println("Invalid Account Number, Try again!");
	
						}
					} 

					while(b){
                    				System.out.print("Enter IFSC Code (AAAA1234567(11 characters)): ");
                    				String za = sc.nextLine();
						if(obj.ifscValidation(za)){
							recipient = recipient +" " + za;
							b = false;
						}
						else{
							System.out.println("Invalid IFSC code");
						}
					} 
                    			method = "Bank Transfer";
                    			break;

                		case 2:
					boolean a = false;
					do{
                    				System.out.print("Enter UPI ID: ");
						recipient = sc.nextLine();
						if(obj.upiValidation(recipient,obj,reg)){
							a = true;
						}
						else{
							System.out.println("Invalid UPI Id, Try again!");
						}
					}
					while(!a);
                    			method = "UPI Transfer";
                    			break;

                		case 3:

                  			System.out.print("Enter Phone Number: ");
                  			recipient = sc.nextLine();
                    			if(!reg.phoneValidation(recipient)){
                        			System.out.println("Invalid phone number.");
                        			continue;
                    			}
                    			method = "Phone Transfer";
                    			break;

                		default:
                    			System.out.println("Invalid option.");
                    			continue;
            		}

            		// Now perform the transfer
            		if(obj.performTransfer(user, sc, recipient, method)){
                		System.out.println("Money transferred successfully to " + recipient + " via " + method + ".");
            		}
        	}
    	}

    	private boolean performTransfer(PayMate user, Scanner sc, String recipient, String method){
		WalletMenu menu = new WalletMenu();
        	System.out.print("Enter Amount (Rs) : ");
        	double amount = sc.nextDouble();
        	sc.nextLine(); 
        	if(amount <= 0){
            		System.out.println("Amount must be greater than zero.");
            		return false;
        	}
		if(!user.getWallet().verifyPin(sc)){
                	System.out.println("PIN verification failed.");
                	return false;
        	}
        	if(!user.getWallet().deduct(amount,method + " to " + recipient)){
            		System.out.println("Insufficient balance. Redirecting to Wallet...");
            		menu.show(user);
            		return false;
        	}

        	return true;
    	}
}
