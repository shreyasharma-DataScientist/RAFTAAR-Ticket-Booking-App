package ticket.booking;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;
import java.util.Map.Entry;
import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.service.UserBookingService;
import ticket.booking.util.UserServiceUtil;

public class App {
    public static void main(String[] args) {
        System.out.println("Running Train Booking System");
        Scanner scanner = new Scanner(System.in);
        int option = 0;

        UserBookingService userBookingService;
        try {
            userBookingService = new UserBookingService();
        } catch (IOException var21) {
            System.out.println("There is something wrong");
            return;
        }

        while(true) {
            while(option != 7) {
                System.out.println("Choose option");
                System.out.println("1. Sign up");
                System.out.println("2. Login");
                System.out.println("3. Fetch Bookings");
                System.out.println("4. Search Trains");
                System.out.println("5. Book a Seat");
                System.out.println("6. Cancel my Booking");
                System.out.println("7. Exit the App");
                option = scanner.nextInt();
                Train trainSelectedForBooking = new Train();
                switch(option) {
                    case 1:
                        System.out.println("Enter the username to signup");
                        String nameToSignUp = scanner.next();
                        System.out.println("Enter the password to signup");
                        String passwordToSignUp = scanner.next();
                        User userToSignup = new User(nameToSignUp, passwordToSignUp, UserServiceUtil.hashPassword(passwordToSignUp), new ArrayList(), UUID.randomUUID().toString());
                        userBookingService.signUp(userToSignup);
                        break;
                    case 2:
                        System.out.println("Enter the username to Login");
                        String nameToLogin = scanner.next();
                        System.out.println("Enter the password to signup");
                        String passwordToLogin = scanner.next();
                        User userToLogin = new User(nameToLogin, passwordToLogin, UserServiceUtil.hashPassword(passwordToLogin), new ArrayList(), UUID.randomUUID().toString());

                        try {
                            userBookingService = new UserBookingService(userToLogin);
                            break;
                        } catch (IOException var20) {
                            return;
                        }
                    case 3:
                        System.out.println("Fetching your bookings");
                        userBookingService.fetchBookings();
                        break;
                    case 4:
                        System.out.println("Type your source station");
                        String source = scanner.next();
                        System.out.println("Type your destination station");
                        String dest = scanner.next();
                        List trains = userBookingService.getTrains(source, dest);
                        int index = 1;
                        Iterator var22 = trains.iterator();

                        while(var22.hasNext()) {
                            Train t = (Train)var22.next();
                            System.out.println(index + " Train id : " + t.getTrainId());
                            Iterator var26 = t.getStationTimes().entrySet().iterator();

                            while(var26.hasNext()) {
                                Entry entry = (Entry)var26.next();
                                System.out.println("station " + (String)entry.getKey() + " time: " + (String)entry.getValue());
                            }
                        }

                        System.out.println("Select a train by typing 1,2,3...");
                        trainSelectedForBooking = (Train)trains.get(scanner.nextInt());
                        break;
                    case 5:
                        System.out.println("Select a seat out of these seats");
                        List seats = userBookingService.fetchSeats(trainSelectedForBooking);
                        Iterator var16 = seats.iterator();

                        while(var16.hasNext()) {
                            List row = (List)var16.next();
                            Iterator var18 = row.iterator();

                            while(var18.hasNext()) {
                                Integer val = (Integer)var18.next();
                                System.out.print(val + " ");
                            }

                            System.out.println();
                        }

                        System.out.println("Select the seat by typing the row and column");
                        System.out.println("Enter the row");
                        int row = scanner.nextInt();
                        System.out.println("Enter the column");
                        int col = scanner.nextInt();
                        System.out.println("Booking your seat....");
                        Boolean booked = userBookingService.bookTrainSeat(trainSelectedForBooking, row, col);
                        if (booked.equals(Boolean.TRUE)) {
                            System.out.println("Booked! Enjoy your journey");
                        } else {
                            System.out.println("Can't book this seat");
                        }
                }
            }

            return;
        }
    }
}
