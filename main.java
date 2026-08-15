import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static TrainDatabase database = new TrainDatabase();

    static BookingManager bookingManager = new BookingManager();

    public static void main(String[] args) {

        database.loadTrains("data/trains.csv");

        VoiceAssistant.speak(
                "Welcome to Voice Rail, an accessible railway booking system."
        );

        while (true) {

            System.out.println();
            System.out.println("VOICE RAIL");
            System.out.println("1. Book Ticket");
            System.out.println("2. Search Train");
            System.out.println("3. Exit");

            VoiceAssistant.speak(
                    "Please say Book Ticket, Search Train, or Exit."
            );

            System.out.print("Command: ");

            String command = scanner.nextLine().toLowerCase();

            if (command.contains("book")) {

                bookTicket();

            } else if (command.contains("search")) {

                searchTrain();

            } else if (command.contains("exit")) {

                VoiceAssistant.speak(
                        "Thank you for using Voice Rail. Goodbye."
                );

                break;

            } else {

                VoiceAssistant.speak(
                        "I did not understand your command. Please try again."
                );
            }
        }

        scanner.close();
    }

    public static void bookTicket() {

        VoiceAssistant.speak(
                "Starting ticket booking."
        );


        VoiceAssistant.speak(
                "Please enter your source station."
        );

        System.out.print("Source: ");

        String source = scanner.nextLine().trim();

        VoiceAssistant.speak(
                "Please enter your destination station."
        );

        System.out.print("Destination: ");

        String destination = scanner.nextLine().trim();


        VoiceAssistant.speak(
                "Searching for available trains."
        );

        List<Train> results =
                database.searchTrains(source, destination);


        if (results.isEmpty()) {

            VoiceAssistant.speak(
                    "No trains were found for this route."
            );

            return;
        }


        VoiceAssistant.speak(
                results.size() + " trains were found."
        );


        System.out.println();
        System.out.println("        AVAILABLE TRAINS");
   


        for (int i = 0; i < results.size(); i++) {

            Train train = results.get(i);

            System.out.println();
            System.out.println("Train " + (i + 1));
            System.out.println("-------------------------------");

            System.out.println(
                    "Train Name: " + train.getTrainName()
            );

            System.out.println(
                    "Train Number: " + train.getTrainNumber()
            );

            System.out.println(
                    "Departure: " + train.getDeparture()
            );

            System.out.println(
                    "Arrival: " + train.getArrival()
            );

            System.out.println(
                    "Distance: " + train.getDistance()
            );

            System.out.println(
                    "Journey Time: " + train.getTotalTime()
            );
        }

        VoiceAssistant.speak(
                "Please select a train by entering its number."
        );

        System.out.print("Train choice: ");

        int choice;

        try {

            choice = Integer.parseInt(
                    scanner.nextLine()
            );

        } catch (NumberFormatException e) {

            VoiceAssistant.speak(
                    "Invalid train selection."
            );

            return;
        }


        if (choice < 1 || choice > results.size()) {

            VoiceAssistant.speak(
                    "Invalid train selection."
            );

            return;
        }


        Train selectedTrain =
                results.get(choice - 1);


        VoiceAssistant.speak(
                "You selected " +
                selectedTrain.getTrainName()
        );

        VoiceAssistant.speak(
                "Please enter your travel date."
        );

        System.out.print("Travel date: ");

        String travelDate =
                scanner.nextLine().trim();

        VoiceAssistant.speak(
                "Please enter the passenger's full name."
        );

        System.out.print("Passenger name: ");

        String name =
                scanner.nextLine().trim();

        int age;

        while (true) {

            VoiceAssistant.speak(
                    "Please enter passenger age."
            );

            System.out.print("Age: ");

            try {

                age = Integer.parseInt(
                        scanner.nextLine()
                );

                if (age > 0 && age <= 120) {
                    break;
                }

                VoiceAssistant.speak(
                        "Please enter a valid age."
                );

            } catch (NumberFormatException e) {

                VoiceAssistant.speak(
                        "Please enter the age as a number."
                );
            }
        }

        VoiceAssistant.speak(
                "Please enter passenger gender."
        );

        System.out.print("Gender: ");

        String gender =
                scanner.nextLine().trim();

        VoiceAssistant.speak(
                "Please select your travel class."
        );

        System.out.println();
        System.out.println("1. Sleeper");
        System.out.println("2. Third AC");
        System.out.println("3. Second AC");
        System.out.println("4. First AC");

        System.out.print("Class: ");

        String travelClassChoice =
                scanner.nextLine().trim();

        String travelClass;

        switch (travelClassChoice) {

            case "1":
                travelClass = "Sleeper";
                break;

            case "2":
                travelClass = "Third AC";
                break;

            case "3":
                travelClass = "Second AC";
                break;

            case "4":
                travelClass = "First AC";
                break;

            default:
                VoiceAssistant.speak(
                        "Invalid class selection."
                );
                return;
        }

        Booking booking =
                new Booking(
                        name,
                        age,
                        gender,
                        selectedTrain,
                        travelDate,
                        travelClass
                );




        System.out.println();
        System.out.println("BOOKING SUMMARY");

        System.out.println(
                "Passenger: " + name
        );

        System.out.println(
                "Age: " + age
        );

        System.out.println(
                "Gender: " + gender
        );

        System.out.println(
                "Train: " +
                selectedTrain.getTrainName()
        );

        System.out.println(
                "Train Number: " +
                selectedTrain.getTrainNumber()
        );

        System.out.println(
                "From: " +
                selectedTrain.getSource()
        );

        System.out.println(
                "To: " +
                selectedTrain.getDestination()
        );

        System.out.println(
                "Date: " + travelDate
        );

        System.out.println(
                "Class: " + travelClass
        );


        // CONFIRMATION

        VoiceAssistant.speak(
                "Please confirm your booking. " +
                "Enter Confirm or Cancel."
        );

        System.out.print("Confirmation: ");

        String confirmation =
                scanner.nextLine()
                        .trim()
                        .toLowerCase();


        if (!confirmation.contains("confirm")) {

            VoiceAssistant.speak(
                    "Your booking has been cancelled."
            );

            return;
        }


        // PAYMENT

        VoiceAssistant.speak(
                "Please select a payment method."
        );

        System.out.println();
        System.out.println("1. UPI");
        System.out.println("2. Card");
        System.out.println("3. Net Banking");

        System.out.print("Payment method: ");

        String payment =
                scanner.nextLine().trim();


        if (!payment.equals("1")
                && !payment.equals("2")
                && !payment.equals("3")) {

            VoiceAssistant.speak(
                    "Invalid payment method. Booking cancelled."
            );

            return;
        }


        VoiceAssistant.speak(
                "Processing payment."
        );


        // COMPLETE BOOKING

        bookingManager.completeBooking(booking);
    }


    public static void searchTrain() {

        VoiceAssistant.speak(
                "Please enter your source station."
        );

        System.out.print("Source: ");

        String source =
                scanner.nextLine().trim();


        VoiceAssistant.speak(
                "Please enter your destination station."
        );

        System.out.print("Destination: ");

        String destination =
                scanner.nextLine().trim();


        VoiceAssistant.speak(
                "Searching for trains."
        );


        List<Train> results =
                database.searchTrains(
                        source,
                        destination
                );


        if (results.isEmpty()) {

            VoiceAssistant.speak(
                    "No trains were found."
            );

            return;
        }


        VoiceAssistant.speak(
                results.size() +
                " trains were found."
        );


        System.out.println();
        System.out.println("SEARCH RESULTS");
        for (Train train : results) {

            System.out.println();

            System.out.println(
                    "Train Name: " +
                    train.getTrainName()
            );

            System.out.println(
                    "Train Number: " +
                    train.getTrainNumber()
            );

            System.out.println(
                    "From: " +
                    train.getSource()
            );

            System.out.println(
                    "To: " +
                    train.getDestination()
            );

            System.out.println(
                    "Departure: " +
                    train.getDeparture()
            );

            System.out.println(
                    "Arrival: " +
                    train.getArrival()
            );

            System.out.println(
                    "Distance: " +
                    train.getDistance()
            );

            System.out.println(
                    "Journey Time: " +
                    train.getTotalTime()
            );
        }
    }
}
