package p1;

import java.util.Scanner;

public class HotelBooking{

    static String[] cities = {
        "Hyderabad",
        "Vijayawada",
        "Vizag",
        "Guntur",
        "Warangal"
    };

    static String[][] hotels = {
        {"Hotel Taj", "Hotel Pearl"},
        {"Hotel River", "Hotel Gateway"},
        {"Sea View Inn", "Blue Waters"},
        {"Hotel G Square", "The Central Inn"},
        {"Hotel Warangal Palace", "Green Meadows"}
    };

    public void bookHotel(PayMate user){
        Scanner sc = new Scanner(System.in);
        WalletMenu menu = new WalletMenu();
        final int AC_PRICE = 1000;
        final int NON_AC_PRICE = 700;

        while(true){
            System.out.println("\n--- Hotel Booking ---");
            System.out.println("Available Cities:");
            for(int i = 0; i < cities.length; i++){
                System.out.println((i + 1) + ". " + cities[i]);
            }
            System.out.println("0. Exit to Home");
            System.out.print("Enter Your Choice: ");
            int cityChoice = sc.nextInt();
            sc.nextLine();

            if(cityChoice == 0)
                return;
            if(cityChoice < 1 || cityChoice > cities.length){
                System.out.println("Invalid choice.");
                continue;
            }

            String city = cities[cityChoice - 1];
            String[] selectedHotels = hotels[cityChoice - 1];

            System.out.println("Hotels in " + city + ":");
            for(int i = 0; i < selectedHotels.length; i++){
                System.out.println((i + 1) + ". " + selectedHotels[i]);
            }

            System.out.print("Select Hotel: ");
            int hotelChoice = sc.nextInt();
            sc.nextLine();

            if(hotelChoice < 1 || hotelChoice > selectedHotels.length){
                System.out.println("Invalid hotel selection.");
                continue;
            }

            System.out.println("Room Type:");
            System.out.println("1. AC Room (Rs 1000 per person)");
            System.out.println("2. Non-AC Room (Rs 700 per person)");
            System.out.print("Choose Room Type: ");
            int roomType = sc.nextInt();

            System.out.print("Number of Persons: ");
            int persons = sc.nextInt();
            sc.nextLine();

            if(roomType != 1 && roomType != 2){
                System.out.println("Invalid room type.");
                continue;
            }

            if(persons <= 0){
                System.out.println("Number of persons must be at least 1.");
                continue;
            }

            int costPerPerson = (roomType == 1) ? AC_PRICE : NON_AC_PRICE;
            double totalCost = costPerPerson * persons;
            System.out.println("Total Booking Cost: Rs " + totalCost);

            if(!user.getWallet().verifyPin(sc)){
                System.out.println("PIN verification failed. Returning to home.");
                return;
            }

            if(!user.getWallet().deduct(totalCost, "Hotel Booking at " + city + " - " + selectedHotels[hotelChoice - 1])){
                System.out.println("Insufficient balance. Redirecting to wallet...");
                menu.show(user);
                return;
            }

            System.out.println("Booking confirmed at " + selectedHotels[hotelChoice - 1] + " in " + city);
        }
    }
}
