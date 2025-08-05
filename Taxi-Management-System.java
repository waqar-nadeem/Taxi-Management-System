import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class TaxiManagementSystem {

    static class Driver {
        private String name;

        public Driver(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    static class Taxi {
        private String taxiNumber;
        private Driver driver;
        private String status;

        public Taxi(String taxiNumber, Driver driver) {
            this.taxiNumber = taxiNumber;
            this.driver = driver;
            this.status = "Available";
        }

        public String getTaxiNumber() {
            return taxiNumber;
        }

        public Driver getDriver() {
            return driver;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String newStatus) {
            this.status = newStatus;
        }
    }

    static class TaxiManager {
        private List<Taxi> taxiList = new ArrayList<>();
        private List<Driver> driverList = new ArrayList<>();

        public void addDriver(String name) {
            driverList.add(new Driver(name));
            System.out.println("Driver added successfully.");
        }

        public Driver findDriverByName(String name) {
            for (Driver d : driverList) {
                if (d.getName().equalsIgnoreCase(name)) {
                    return d;
                }
            }
            return null;
        }

        public void addTaxi(String taxiNumber, String driverName) {
            for (Taxi t : taxiList) {
                if (t.getTaxiNumber().equalsIgnoreCase(taxiNumber)) {
                    System.out.println("Taxi with number " + taxiNumber + " already exists.");
                    return;
                }
            }
            if (taxiNumber == null || taxiNumber.trim().isEmpty()) {
                System.out.println("Invalid taxi number. Please enter a valid taxi number.");
                return;
            }
            Driver driver = null;
            if (driverName != null && !driverName.trim().isEmpty()) {
                driver = findDriverByName(driverName);
                if (driver == null) {
                    System.out.println("Driver not found. Please add the driver first.");
                    return;
                }
            }
            taxiList.add(new Taxi(taxiNumber, driver));
            System.out.println("Taxi added successfully.");
        }

        public void viewAllTaxis() {
            if (taxiList.isEmpty()) {
                System.out.println("No taxis registered yet.\n");
                return;
            }
            System.out.println();
            System.out.printf("%-15s %-20s %-10s%n", "Taxi Number", "Driver Name", "Status");
            System.out.println("------------------------------------------------------");
            for (Taxi taxi : taxiList) {
                System.out.printf("%-15s %-20s %-10s%n",
                    taxi.getTaxiNumber(),
                    taxi.getDriver() != null ? taxi.getDriver().getName() : "Unassigned",
                    taxi.getStatus());
            }
            System.out.println();
        }

        public void searchAvailableTaxis() {
            boolean found = false;
            System.out.println();
            System.out.printf("%-15s %-20s %-10s%n", "Taxi Number", "Driver Name", "Status");
            System.out.println("------------------------------------------------------");
            for (Taxi taxi : taxiList) {
                if (taxi.getStatus().equalsIgnoreCase("Available")) {
                    System.out.printf("%-15s %-20s %-10s%n",
                        taxi.getTaxiNumber(),
                        taxi.getDriver() != null ? taxi.getDriver().getName() : "Unassigned",
                        taxi.getStatus());
                    found = true;
                }
            }
            if (!found) {
                System.out.println("No available taxis found.");
            }
            System.out.println();
        }

        public void linkDriverToTaxi(String taxiNumber, String driverName) {
            Taxi taxi = null;
            for (Taxi t : taxiList) {
                if (t.getTaxiNumber().equalsIgnoreCase(taxiNumber)) {
                    taxi = t;
                    break;
                }
            }
            if (taxi == null) {
                System.out.println("Error: Taxi number '" + taxiNumber + "' not found. Please enter a valid taxi number that has been created.");
                promptRestartOrExit();
                return;
            }
            Driver driver = findDriverByName(driverName);
            if (driver == null) {
                System.out.println("Error: Driver '" + driverName + "' not found. Please add the driver first.");
                promptRestartOrExit();
                return;
            }
            taxi.driver = driver;
            System.out.println("Driver linked to taxi successfully.");
        }

        public void bookTaxi(String taxiNumber) {
            Taxi taxi = null;
            for (Taxi t : taxiList) {
                if (t.getTaxiNumber().equalsIgnoreCase(taxiNumber)) {
                    taxi = t;
                    break;
                }
            }
            if (taxi == null) {
                System.out.println("Taxi number not found. Please enter a valid taxi number.");
                promptRestartOrExit();
                return;
            }
            if (taxi.getStatus().equalsIgnoreCase("Available")) {
                taxi.setStatus("Booked");
                System.out.println("Taxi " + taxiNumber + " has been booked.");
            } else {
                System.out.println("Taxi " + taxiNumber + " is already booked.");
            }
        }

        private void promptRestartOrExit() {
            Scanner sc = new Scanner(System.in);
            System.out.print("Do you want to restart the operation or exit? (R/E): ");
            String input = sc.nextLine().trim().toUpperCase();
            if (input.equals("E")) {
                System.out.println("Exiting system...");
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaxiManager manager = new TaxiManager();
        int choice;

        do {
            System.out.println("\n--- Taxi Management System ---");
            System.out.println("1. Add New Driver");
            System.out.println("2. Add New Taxi");
            System.out.println("3. Link Driver to Taxi");
            System.out.println("4. View All Taxis");
            System.out.println("5. View Available Taxis");
            System.out.println("6. Book a Taxi");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Driver Name: ");
                    String driverName = sc.nextLine();
                    manager.addDriver(driverName);
                    break;
                case 2:
                    System.out.print("Enter Taxi Number: ");
                    String taxiNumber = sc.nextLine();
                    manager.addTaxi(taxiNumber, "");
                    break;
                case 3:
                    System.out.print("Enter Taxi Number to link: ");
                    String linkTaxiNumber = sc.nextLine();
                    System.out.print("Enter Driver Name to link: ");
                    String linkDriverName = sc.nextLine();
                    manager.linkDriverToTaxi(linkTaxiNumber, linkDriverName);
                    break;
                case 4:
                    manager.viewAllTaxis();
                    break;
                case 5:
                    manager.searchAvailableTaxis();
                    break;
                case 6:
                    System.out.print("Enter Taxi Number to book: ");
                    String bookTaxiNumber = sc.nextLine();
                    manager.bookTaxi(bookTaxiNumber);
                    break;
                case 7:
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 7);
    }
}
