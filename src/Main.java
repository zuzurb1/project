import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ReservationService service = new ReservationService(new LoyaltyDiscountPolicy());
        createSampleData(service);
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    for (Student s : service.getStudents()) {
                        System.out.println(s);
                    }
                    break;
                case "2":
                    for (Equipment e : service.getEquipmentList()) {
                        System.out.println(e.getDisplayText());
                    }
                    break;
                case "3":
                    System.out.print("Enter student id: ");
                    String studentId = scanner.nextLine();
                    System.out.print("Enter equipment id: ");
                    String equipmentId = scanner.nextLine();
                    System.out.print("Enter number of days: ");
                    int days;
                    try {
                        days = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Error: invalid number of days.");
                        break;
                    }
                    service.createReservation(studentId, equipmentId, days);
                    break;
                case "4":
                    System.out.print("Enter reservation id: ");
                    String reservationId = scanner.nextLine();
                    service.returnEquipment(reservationId);
                    break;
                case "5":
                    service.printActiveReservations();
                    break;
                case "6":
                    service.printReport();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Unknown option.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("1. Display students");
        System.out.println("2. Display equipment");
        System.out.println("3. Create reservation");
        System.out.println("4. Return equipment");
        System.out.println("5. Show active reservations");
        System.out.println("6. Show report");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }

    private static void createSampleData(ReservationService service) {
        service.addStudent(new Student("S001", "Anna Kowalska", "12c", 120));
        service.addStudent(new Student("S002", "Marek Nowak", "12c", 40));
        service.addStudent(new Student("S003", "Julia Zielinska", "13a", 0));

        service.addEquipment(new LaptopSet("E001", "Lenovo ThinkPad Lab", 80, 32, true));
        service.addEquipment(new LaptopSet("E002", "Dell XPS Demo", 100, 16, false));
        service.addEquipment(new CameraKit("E003", "Sony Content Kit", 90, 3, true));
        service.addEquipment(new CameraKit("E004", "Canon Interview Kit", 70, 1, true));
    }
}
