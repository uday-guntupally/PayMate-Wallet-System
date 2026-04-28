package p1;

import java.util.Scanner;

public class BookingSystem {

	private int findCityIndex(String[] cities, String name){
        	for(int i = 0; i < cities.length; i++){
            		if (cities[i].equalsIgnoreCase(name.trim())) 
				return i;
        	}
        	return -1;
    	}

    	public void book(PayMate user){
        	Scanner sc = new Scanner(System.in);
		WalletMenu menu = new WalletMenu();
		BookingSystem book = new BookingSystem();
        	String[] cities = {"Hyderabad", "Vijayawada", "Vizag"};

        	// Distance matrix (row and column order same as cities)
        	int[][] distances = {
            		{0, 275, 620},      // Hyderabad
            		{275, 0, 350},      // Vijayawada
            		{620, 350, 0}       // Vizag
        	};

       	 	while (true){
            		System.out.println("\n--- Booking Menu ---");
            		System.out.println("1. Train");
            		System.out.println("2. Bus");
            		System.out.println("3. Flight");
            		System.out.println("0. Exit to Home");
            		System.out.print("Choose option: ");
            		int mode = sc.nextInt();
            		sc.nextLine();

	    		String method = "";
	    		if(mode == 1){
				method = "Train";
	    		}
	    		else if(mode == 2){
				method = "Bus";
	    		}	
	    		else{
				method = "Flight";
	    		}

            		if(mode == 0) 
				return;
            
			if(mode < 1 || mode > 3){
                		System.out.println("Invalid mode. Try again.");
                		continue;
            		}

            		System.out.println("Available Cities: Hyderabad, Vijayawada, Vizag");

            		System.out.print("Enter Starting City: ");
            		String start = sc.nextLine();
            		System.out.print("Enter Destination City: ");
            		String end = sc.nextLine();

            		int startIndex = book.findCityIndex(cities, start);
            		int endIndex = book.findCityIndex(cities, end);

            		if(startIndex == -1 || endIndex == -1 || startIndex == endIndex){
                		System.out.println("Invalid city selection.");
                		continue;
            		}

            		int distance = distances[startIndex][endIndex];
            		int rate = mode; // 1 for Train, 2 for Bus, 3 for Flight
            		double fare = distance * rate;

            		System.out.println("Distance: " + distance + " km");
            		System.out.println("Fare: Rs " + fare);
            		System.out.print("Confirm booking? (yes/no): ");
            		String confirm = sc.nextLine();

            		if(!confirm.equalsIgnoreCase("yes")){
                		System.out.println("Booking cancelled.");
                		continue;
            		}

            		if(!user.getWallet().verifyPin(sc)){
                		System.out.println("PIN verification failed.");
                		return;
            		}

            		if(!user.getWallet().deduct(fare, method + "Booking from " + start + " to " + end)){
                		System.out.println("Not enough balance. Redirecting to wallet.");
                		menu.show(user);
                		return;
            		}

            		System.out.println(method + "Booking confirmed from " + start + " to " + end);
        	}
    	}
}
