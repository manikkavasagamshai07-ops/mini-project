import java.util.Scanner;

class Car {
    int carId;
    String carName;
    double rentPerDay;
    boolean available;

    Car(int id, String name, double rent) {
        carId = id;
        carName = name;
        rentPerDay = rent;
        available = true;
    }
}

public class CarRentalSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating some cars
        Car car1 = new Car(1, "Toyota", 2000);
        Car car2 = new Car(2, "Honda", 1800);
        Car car3 = new Car(3, "Hyundai", 1500);

        int choice;

        do {

            System.out.println("\n===== Car Rental System =====");
            System.out.println("1. Show Cars");
            System.out.println("2. Rent Car");
            System.out.println("3. Return Car");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Cars:");
                    showCar(car1);
                    showCar(car2);
                    showCar(car3);
                    break;

                case 2:
                    System.out.print("Enter Car ID to Rent: ");
                    int rentId = sc.nextInt();

                    if (rentId == car1.carId && car1.available) {
                        rentCar(car1, sc);
                    } else if (rentId == car2.carId && car2.available) {
                        rentCar(car2, sc);
                    } else if (rentId == car3.carId && car3.available) {
                        rentCar(car3, sc);
                    } else {
                        System.out.println("Car not available!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Car ID to Return: ");
                    int returnId = sc.nextInt();

                    if (returnId == car1.carId) {
                        car1.available = true;
                    } else if (returnId == car2.carId) {
                        car2.available = true;
                    } else if (returnId == car3.carId) {
                        car3.available = true;
                    }

                    System.out.println("Car Returned Successfully!");
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");

            }

        } while (choice != 4);

        sc.close();
    }

    static void showCar(Car car) {
        System.out.println("ID: " + car.carId +
                " Name: " + car.carName +
                " Rent/Day: " + car.rentPerDay +
                " Available: " + car.available);
    }

    static void rentCar(Car car, Scanner sc) {

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        double total = days * car.rentPerDay;

        System.out.println("Total Rent = " + total);

        car.available = false;

        System.out.println("Car rented successfully!");
    }
}