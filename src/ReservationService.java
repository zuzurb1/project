import java.util.ArrayList;
import java.util.List;

public class ReservationService {
    private final List<Student> students = new ArrayList<>();
    private final List<Equipment> equipmentList = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();
    private final DiscountPolicy discountPolicy;

    public ReservationService(DiscountPolicy discountPolicy) {
        this.discountPolicy = discountPolicy;
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Equipment> getEquipmentList() {
        return equipmentList;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addEquipment(Equipment equipment) {
        equipmentList.add(equipment);
    }

    public Reservation createReservation(String studentId, String equipmentId, int days) {
        if (days < 1 || days > 14) {
            System.out.println("Error: number of days must be between 1 and 14.");
            return null;
        }
        Student student = findStudentById(studentId);
        if (student == null) {
            System.out.println("Error: student " + studentId + " not found.");
            return null;
        }
        Equipment equipment = findEquipmentById(equipmentId);
        if (equipment == null) {
            System.out.println("Error: equipment " + equipmentId + " not found.");
            return null;
        }
        if (!equipment.isAvailable()) {
            System.out.println("Error: equipment " + equipmentId + " is not available.");
            return null;
        }
        String reservationId = generateReservationId();
        Reservation reservation = new Reservation(reservationId, student, equipment, days);
        equipment.setAvailable(false);
        reservations.add(reservation);
        double cost = reservation.calculateTotalCost(discountPolicy);
        System.out.println("Reservation " + reservationId + " created.");
        System.out.println("Equipment: " + equipment.getName());
        System.out.println("Cost: " + String.format("%.2f", cost) + " PLN");
        System.out.println("Status: " + reservation.getStatus());
        return reservation;
    }

    public void returnEquipment(String reservationId) {
        Reservation reservation = findReservationById(reservationId);
        if (reservation == null) {
            System.out.println("Error: reservation " + reservationId + " not found.");
            return;
        }
        if (reservation.getStatus() != ReservationStatus.ACTIVE) {
            System.out.println("Error: reservation " + reservationId + " is not active.");
            return;
        }
        reservation.setStatus(ReservationStatus.RETURNED);
        reservation.getEquipment().setAvailable(true);
        double cost = reservation.calculateTotalCost(discountPolicy);
        int points = (int) (cost / 10);
        reservation.getStudent().addLoyaltyPoints(points);
        System.out.println("Equipment returned. The student received " + points + " loyalty points.");
    }

    public void printActiveReservations() {
        System.out.println("Active reservations:");
        for (Reservation r : reservations) {
            if (r.getStatus() == ReservationStatus.ACTIVE) {
                System.out.println(r.getDisplayText());
            }
        }
    }

    public void printReport() {
        System.out.println("Completed reservations:");
        double totalRevenue = 0;
        for (Reservation r : reservations) {
            if (r.getStatus() == ReservationStatus.RETURNED) {
                double cost = r.calculateTotalCost(discountPolicy);
                totalRevenue += cost;
                System.out.println(r.getDisplayText() + " | cost: " + String.format("%.2f", cost) + " PLN");
            }
        }
        System.out.println("Total revenue: " + String.format("%.2f", totalRevenue) + " PLN");
        Student topStudent = findTopLoyaltyStudent();
        if (topStudent != null) {
            System.out.println("Top loyalty student: " + topStudent.getFullName()
                    + " (" + topStudent.getId() + "), points: " + topStudent.getLoyaltyPoints());
        } else {
            System.out.println("No students found.");
        }
    }

    private Student findStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    private Equipment findEquipmentById(String id) {
        for (Equipment e : equipmentList) {
            if (e.getId().equalsIgnoreCase(id)) {
                return e;
            }
        }
        return null;
    }

    private Reservation findReservationById(String id) {
        for (Reservation r : reservations) {
            if (r.getId().equalsIgnoreCase(id)) {
                return r;
            }
        }
        return null;
    }

    private String generateReservationId() {
        int number = reservations.size() + 1;
        return String.format("R%03d", number);
    }

    private Student findTopLoyaltyStudent() {
        Student best = null;
        for (Student s : students) {
            if (best == null || s.getLoyaltyPoints() > best.getLoyaltyPoints()) {
                best = s;
            }
        }
        return best;
    }
}

