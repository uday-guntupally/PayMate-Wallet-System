package p1;

import java.util.*;
import p1.Sendotp;
public class Registration extends register{
	static Scanner sc = new Scanner(System.in);
    	static PayMate user = null;
	static boolean register = false;


	@Override
	public void register(){
		if(register){
			System.out.println("\n You have already Registered, Please Login.");
			return;
		}
		System.out.println();
        	System.out.println("=== PayMate Registration ===");
		System.out.println();
        	System.out.print("Enter Your Name: ");
        	String name = sc.next();

        	System.out.print("Enter Your Mobile: ");
		String s = sc.next();
		
        	while (!phoneValidation(s)){
            		System.out.println("Invalid number. Enter again: ");
			s = sc.next();
	 	}
        	
		long phone = Long.parseLong(s);

        	String email = "";
        	while (true) {
            		System.out.print("Enter Your Original Email ID for Verification: ");
            		email = sc.next().toLowerCase().trim();
			char ch1 = '@';
			int count=0;
			for(int i=0;i<email.length();i++){
				char ch2 = email.charAt(i);
				if(ch1 == ch2){
					count++;
				}
			}
			int len = (email.length() - 10);
			if(len !=0 && count==1){
				String e = email.substring(len);
            			if(e.equals("@gmail.com")){ 
					break;
				}
            			System.out.println("Invalid email format. Try again.");
			}
			else{
				System.out.println("Invalid email format. Try again.");
				return;
			}
        	}

        	// int otp = (int)(Math.random() * 9000) + 1000;
    		// System.out.println("Your OTP is: " + otp); 
		int otp = Sendotp.sendOTP(email);
		
        	int attempts = 3;
		System.out.print("Enter OTP: ");
        	while(attempts-- > 0){
            		
            		if(sc.hasNextInt() && sc.nextInt() == otp){
				System.out.println("Password must contain exactly 8 characters, atleast one lower,one capital,one special and one integer charcters.");
				boolean z = false;
				String password = "";
				while(!z){
                			System.out.print("Set Your Password: ");
                			password = sc.next();
					if(!passwordValidation(password)){
						System.out.println("Invalid Password Format, Try again!");
					}
					else{
						z = true;
					}
				}
                		user = new PayMate(name, email, phone, password);
				register = true;
                		System.out.println("\nRegistration Successful!");
                		return;
            		} 
			else{
                		System.out.println("Incorrect OTP. Attempts left: " + attempts);
				if(attempts > 0){
					System.out.print("Enter OTP: ");
                			if(!sc.hasNextInt()){ 
						sc.next();
					} 
				}
            		}
        	}
       		System.out.println("\nToo many incorrect attempts. Registration failed.");
    	}


	public void loginPage(Registration obj){
		System.out.println();
        	if (user == null){
            		System.out.println("No user registered. Please register first.");
            		return;
        	}

        	System.out.println("=== PayMate Login ===");
		System.out.println();
        	while(true){
            		System.out.print("Enter Username: ");
            		if(sc.next().equals(user.getUsername())){
                		int attempts = 3;
                		while(attempts-- > 0) {
                    			System.out.print("Enter Password: ");
                    			if(sc.next().equals(user.getPassword())){
                        			System.out.println("Login Successful!");
                        			obj.homePage();
                        			return;
                    			} 
					else{
                        			System.out.println("Wrong password. Attempts left: " + attempts);
                        			if (attempts == 0) {
                            				System.out.println("Resetting password...");
                            				obj.changePassword();
                        			}
                    			}
                		}
            		} 
			else{
                		System.out.println("Username does not exist. Try again.");
            		}
        	}
    	}

    	public void homePage() {
        	System.out.println("\n=== Welcome to PayMate Home ===");
	
		Wallet wallet = user.getWallet();
		if(wallet.money == false){
			System.out.println("\nPlease add money in wallet.");
			System.out.println("\nBy default wallet pin is \"1234\", please change Your Pin for Security Reasons");
		}
        	while (true) {
            		System.out.println("\nChoose a service:");
			System.out.println("1. Profile");
            		System.out.println("2. Wallet");
            		System.out.println("3. Money Transfer");
            		System.out.println("4. Hotel Booking");
            		System.out.println("5. Travel Booking");
            		System.out.println("6. Movie Booking");
            		System.out.println("7. Logout");
			System.out.print("Enter your choice: ");
            		if (!sc.hasNextInt()) {
                		System.out.println("Invalid input. Please enter a number.");
                		sc.next();
                		continue;
            		}
			MovieBooking mb = new MovieBooking();
			Profile p = new Profile();
			WalletMenu wm = new WalletMenu();
			MoneyTransfer mt = new MoneyTransfer();
			HotelBooking hb = new HotelBooking();
            		int choice = sc.nextInt();
			BookingSystem bs = new BookingSystem();
            		switch (choice) {
				case 1: 
					p.showProfile(user);
					break; 
                		case 2: 
					wm.show(user);
					break; 
                		case 3: 
					System.out.println("Money Transfer selected");
					mt.transfer(user); 
					break;
                		case 4: 
					System.out.println("Hotel Booking selected"); 
					hb.bookHotel(user);
					break;
                		case 5: 
					System.out.println("Travel Booking selected"); 
					bs.book(user);
					break;
                		case 6: 
					System.out.println("Movie Tickets selected"); 
					mb.bookMovie(user);
					break;
                		case 7: 
                    			System.out.println("\nLogged out. Returning to main menu.");
                    			return;

                		default:
		 			System.out.println("Invalid option.");
					break;
            		}
        	}
    	}

	

    	
    	public void changePassword(){
        	while(true){
            		System.out.print("Enter your registered email: ");
            		String emailInput = sc.next().toLowerCase();
            		if(!emailInput.contains("@gmail.com")) {
                		System.out.println("Invalid Email Format.");
            		} 
			else if(!emailInput.equals(user.getEmail())) {
                		System.out.println("Email not found.");
            		} 
			else {
                		System.out.print("Enter New Password: ");
				String newPass = sc.next();
				if(passwordValidation(newPass)){
					user.setPassword(newPass);
                			System.out.println("Password changed successfully.");
                			return;
				}
				else{
					System.out.println("Wrong password.");
                		}
            		}
        	}
    	}

	public boolean phoneValidation(String num){
		if(!(num.startsWith("6") || num.startsWith("7") || num.startsWith("8") || num.startsWith("9"))){
			return false;
		}
		int n = num.length();
		if(n != 10){
			return false;
		}
		for(int i=0;i<n;i++){
			char ch = num.charAt(i);
			if(!(ch>='0' && ch<='9')){
				return false;
			}
		}
		return true;	
	}

	public boolean passwordValidation(String s){
		int n = s.length();

		if(n != 8){
			return false;
		}
		int lc = 0, Cc = 0, sc = 0, nc = 0;
		for(int i=0;i<n;i++){
			char ch = s.charAt(i);
			if(ch >= 'a' && ch<='z'){
				lc=1;
			}
			else if(ch>='A' && ch<='Z'){
				Cc =1;
			}
			else if(ch>='0' && ch<='9'){
				nc = 1;
			}
			else if(ch != ' '){
				sc = 1;
			}
			else{
				return false;
			}
		}
		return (lc * Cc * sc * nc) == 1;

	} 

    	public static void main(String[] args) throws Exception{
		

		System.out.print("loading");
		for(int i=1; i<=5; i++){
		    
		    System.out.print(".");
		    Thread.sleep(750);
		   
		}
		System.out.println();
		PayMateLogo logo = new PayMateLogo();
		logo.print();
		
		System.out.println();
        	
		Registration obj = new Registration();
        	while(true){
            		System.out.println("\nSelect from the below:");
            		System.out.println("1. Registration");
            		System.out.println("2. Login");
            		System.out.println("3. Exit");
	    		System.out.print("Enter your Choice: ");
            		if(!sc.hasNextInt()) {
                		System.out.println("Please enter a valid number.");
               			sc.next();
                		continue;
            		}

            		int choice = sc.nextInt();

            		switch (choice) {
                		case 1 :
					obj.register();
					break;
                		case 2 : 
					obj.loginPage(obj);
					break;
                		case 3 : 
                    			System.out.println("\nThank you for using PayMate!");
                    			return;
                		default: 
					System.out.println("Invalid choice. Try again.");
					break;
            		}
       	 	}
    	}

}

