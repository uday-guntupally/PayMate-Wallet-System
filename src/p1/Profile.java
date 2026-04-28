package p1;

import java.util.Scanner;

public class Profile{
	public void showProfile(PayMate user) {
        	Scanner sc = new Scanner(System.in);
        
        	while(true){
            		System.out.println("\n=== Your Profile ===");
            		System.out.println("\n1. View Profile");
            		System.out.println("2. Change Password");
            		System.out.println("3. Update Phone Number");
            		System.out.println("0. Back to Home");
            		System.out.print("Choose option: ");
            
		
            		int choice = sc.nextInt();
            		sc.nextLine();             
            		switch(choice){
                		case 1:
                    			displayProfile(user);
                    			break;
                		case 2:
                    			changePassword(user, sc);
                    			break;
                		case 3:
                    			updatePhoneNumber(user, sc);
                    			break;
                		case 0:
                    			return;
                		default:
                    			System.out.println("Invalid choice!");
            		}	
        	}
    	}
    
    	private static void displayProfile(PayMate user) {
        	System.out.println("\n--- Profile Details ---");
        	System.out.println("Username: " + user.getUsername());
        	System.out.println("Email: " + user.getEmail());
        	System.out.println("Phone: " + user.getPhoneNumber());
    	}
    
    	private static void changePassword(PayMate user, Scanner sc) {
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
					return;
                		}
            		}
        	}
    	}
		
	public static boolean passwordValidation(String s){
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

    
    	private static void updatePhoneNumber(PayMate user, Scanner sc){
		System.out.print("\nEnter password: ");
        	String current = sc.nextLine();
        	Registration reg = new Registration();
        	if(!current.equals(user.getPassword())){
            		System.out.println("Incorrect current password!");
            		return;
        	}
		boolean z = true;
		long newPhone = 122544;
		while(z){
        		System.out.print("\nEnter new phone number: ");
        		newPhone = sc.nextLong();
			sc.nextLine();
			if(reg.phoneValidation(newPhone+"")){
				z = false;	
			}
			else{
				System.out.println("Invalid Format");
			}
        		
		} 
        	user.setPhoneNumber(newPhone);
        	System.out.println("Phone number updated successfully!");
   	}
}