import java.util.*;

class Doctor {
    static int count = 0;
    String id, name, specialization, room;
    double fee;

    Doctor(String name, String specialization, double fee, String room) {
        this.id = "D" + (++count);
        this.name = name;
        this.specialization = specialization;
        this.fee = fee;
        this.room = room;
    }

    public String toString() {
        return id + " | Dr. " + name + " | " + specialization + " | Fee: " + fee + " | Room: " + room;
    }
}

public class Hospital {
    static Scanner sc = new Scanner(System.in);
    static List<Doctor> doctors = new ArrayList<>();

    public static void main(String[] args) {
        seedData();

        while (true) {
            System.out.println("\n=== HOSPITAL MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Doctor");
            System.out.println("2. Show Doctors");
            System.out.println("3. Add Patient - Partner 2 will add");
            System.out.println("4. Book Appointment - Partner 2 will add");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            String choice = sc.nextLine();
            switch (choice) {
                case "1": addDoctor(); break;
                case "2": show(doctors); break;
                case "3": System.out.println("This part will be added by Partner 2"); break;
                case "4": System.out.println("This part will be added by Partner 2"); break;
                case "5": System.out.println("Bye!"); return;
                default: System.out.println("Wrong choice, try again.");
            }
        }
    }

    // Sample data - Partner 1
    static void seedData() {
        doctors.add(new Doctor("Sara Ahmed", "Cardiologist", 2000, "101"));
        doctors.add(new Doctor("Usman Raza", "Dentist", 1500, "102"));
        doctors.add(new Doctor("Hina Malik", "Pediatrician", 1200, "103"));
    }

    static void addDoctor() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Specialization: ");
        String spec = sc.nextLine();
        System.out.print("Consultation Fee: ");
        double fee = Double.parseDouble(sc.nextLine());
        System.out.print("Room No: ");
        String room = sc.nextLine();

        for (Doctor d : doctors) {
            if (d.room.equalsIgnoreCase(room)) {
                System.out.println("Room " + room + " is already taken.");
                return;
            }
        }

        Doctor d = new Doctor(name, spec, fee, room);
        doctors.add(d);
        System.out.println("Doctor added. ID: " + d.id);
    }

    static void show(List<?> list) {
        if (list.isEmpty()) System.out.println("Nothing to show yet.");
        for (Object o : list) System.out.println(o);
    }
}