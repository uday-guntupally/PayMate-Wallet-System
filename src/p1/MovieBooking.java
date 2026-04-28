package p1;

import java.util.Scanner;

public class MovieBooking {
	public void bookMovie(PayMate user) {
        	Scanner sc = new Scanner(System.in);
		WalletMenu menu = new WalletMenu();
        	boolean back = false;
        	final double TICKET_PRICE = 200.0;

        	while(!back){
            		System.out.println("\n--- Movie Booking ---");

            		System.out.print("Enter City: ");
            		String city = sc.nextLine();

            		System.out.print("Select Movie Name: \n1.Bahubali \n2.SALAAR \n3.Mirchi \n4.Sahoo \n5.KALKI 2898 AD \n6.Varsham ");
	    		System.out.print("\nEnter Your Choice: ");
	    		String movie = "SALAAR";
            		switch(sc.nextInt()){
				case 1:
					movie ="Bahubali";
					break;
				case 2:
					movie ="SALAAR";
					break;
				case 3:
					movie ="Mirchi";
					break;
				case 4:
					movie ="Sahoo";
					break;
				case 5:
					movie ="KALKI 2898 AD";
					break;
				case 6:
					movie ="Varsham";
					break;
	    		}
            

            		System.out.print("Enter Number of Tickets: ");
            		int tickets = sc.nextInt();
            		sc.nextLine();

            		if(tickets <= 0){
                		System.out.println("Invalid ticket count. Must be greater than 0.");
                		continue;
            		}

            		double cost = tickets * TICKET_PRICE;
            		System.out.println("Total Cost: Rs" + cost);

            		if(!user.getWallet().verifyPin(sc)){
                		System.out.println("PIN verification failed. Returning to home.");
                		return;
            		}

            		if(!user.getWallet().deduct(cost, "Movie Booking - " + movie +" "+tickets+ " tickets in " + city)){
                		System.out.println("Insufficient balance. Redirecting to Wallet...");
                		menu.show(user);
                		return;
            		}

            		System.out.println("Tickets booked for '" + movie + "' in " + city + " (" + tickets + " tickets).");

            		System.out.println("\n1. Book Another \n0. Exit to Home");
            		int opt = sc.nextInt();
            		sc.nextLine();
            		if (opt == 0) 
				back = true;
        	}
    	}
}
