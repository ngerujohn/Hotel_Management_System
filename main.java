package HotelBookingSystem;
import java.util.Scanner;

public class main {
    static Scanner input = new Scanner(System.in);

    static class Room{
        int roomNumber;
        String customerName;
        String phoneNumber;
        boolean booked;

        Room(int number){
            roomNumber = number;
            customerName = "";
            phoneNumber = "";
            booked = false;
        }
    }
    static Room[] rooms = {
        new Room(1),
        new Room(2),
        new Room(3),
        new Room(4),
        new Room(5)
    };

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("===========================");
            System.out.println("WELCOME TO JONTEZ HOTEL");
            System.out.println("===========================");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View All Bookings");
            System.out.println("4. Search Customer Booking");
            System.out.println("5. Check Out Customer");
            System.out.println("6. Exit");
            System.out.println("============================");

            System.out.print("Enter your choice:");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    viewBookings();
                    break;

                case 4:
                    searchBooking();
                    break;

                case 5:
                    checkOut();
                    break;

                case 6:
                    System.out.println("Thank you for choosing Jontez Hotel!");
                    break;
            
                default:
                    System.out.println("Invalid choice! Try again.");
                    break;
            }

        } while (choice != 6); 

        input.close();
    }
    // Method to display rooms available
    static void viewRooms(){
        System.out.println("--- AVAILABLE ROOMS ---");
        for (Room room : rooms){
            System.out.println("Room" + room.roomNumber + ":");
            if (room.booked) {
                System.out.println("Booked!");
            } else {
                System.out.println("Available");
            }
        }
    }

    //Method to book a room
    static void bookRoom(){
        System.out.println("--- ROOM BOOKING ---");
        viewRooms();

        System.out.print("Enter room number to book:");
        int number = input.nextInt();
        input.nextLine();

        if (number < 1 || number > rooms.length) {
            System.out.println("Invalid room number!");
            return;
        }
        Room room = rooms[number - 1];
        if (room.booked) {
            System.out.println("Sorry! This room is already booked.");
        } else{
            System.out.print("Enter customer name:");
            String name = input.nextLine();
            System.out.print("Enter phone number:");
            String phone = input.nextLine();

            if (name.trim().isEmpty() || phone.trim().isEmpty()) {
                System.out.println("Name and Phone number cannot be empty");
                return;
            }
            room.customerName = name;
            room.phoneNumber = phone;
            room.booked = true;

            System.out.println("Room booked successfully!");
            System.out.println("Customer:" + room.customerName);
            System.out.println("Room Number:" + room.roomNumber);
        }
    }

    // Method to display all bookings
    static void viewBookings(){
        System.out.println("--- ALL HOTEL BOOKINGS ---");
        boolean found = false;
        for (Room room : rooms) {
            if (room.booked) {
                System.out.println("------------------");
                System.out.println("RoomNumber:" + room.roomNumber);
                System.out.println("Customer Name:" + room.customerName);
                System.out.println("Phone Number:" + room.phoneNumber);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No bookings available");
        }
    }

    // Method to search for a customer
    static void searchBooking(){
        System.out.println("--- SEARCH BOOKING ---");
        System.out.print("Enter customer name:");
        String searchName = input.nextLine();
        boolean found = false;

        for(Room room : rooms){
            if (room.booked && room.customerName.equalsIgnoreCase(searchName)){
                System.out.println("Booking Found!");
                System.out.println("Customer: " + room.customerName);
                System.out.println("Room Number:" + room.roomNumber);
                System.out.println("Phone: " + room.phoneNumber);
                found = true;
            }
        }
        if (!found) {
           System.out.println("Customer booking not found!"); 
        }
    }

    // Method to check out a customer
    static void checkOut(){
        System.out.println("--- CUSTOMER CHECKOUT ---");
        System.out.print("Enter room number:");
        int number = input.nextInt();
        input.nextLine();

        if (number < 1 || number > rooms.length) {
            System.out.println("Invalid room number!");
            return;
        }
        Room room = rooms[number - 1];

        if (!room.booked) {
            System.out.println("This room is not currrently booked!");
        } else {
            System.out.println("Customer:" + room.customerName);
            System.out.println("Checking out successfully...");
            room.customerName = "";
            room.phoneNumber = "";
            room.booked = false;
            System.out.println("Room" + number + "is now available!");



        }
    }
}
