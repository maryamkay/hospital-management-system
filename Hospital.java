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
import java.util.*;

class Patient {
    static int count = 0;
    String id, name, disease, contact, billingAddress;
    int age;
    boolean paid = false;

    Patient(String name, int age, String contact, String disease, String billingAddress) {
        this.id = "P" + (++count);
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.disease = disease;
        this.billingAddress = billingAddress;
    }

    public String toString() {
        return id + " | " + name + " | " + age + " | " + contact + " | " + disease
             + " | " + billingAddress + " | " + (paid ? "PAID" : "UNPAID");
    }
}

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

class Appointment {
    Patient patient;
    Doctor doctor;
    String date, time;

    Appointment(Patient patient, Doctor doctor, String date, String time) {
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
    }

    public String toString() {
        return patient.name + " (" + patient.id + ") with Dr. " + doctor.name
             + " on " + date + " at " + time;
    }
}

public class Hospital {
    static Scanner sc = new Scanner(System.in);
    static List<Patient> patients = new ArrayList<>();
    static List<Doctor> doctors = new ArrayList<>();
    static List<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        seedData();

        while (true) {
            System.out.println("\n=== HOSPITAL MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Book Appointment");
            System.out.println("4. Show Patients");
            System.out.println("5. Show Doctors");
            System.out.println("6. Show Appointments");
            System.out.println("7. Mark Patient as Paid");
            System.out.println("8. Show Unpaid Patients");
            System.out.println("9. Exit");
            System.out.print("Choice: ");

            String choice = sc.nextLine();
            switch (choice) {
                case "1": addPatient(); break;
                case "2": addDoctor(); break;
                case "3": bookAppointment(); break;
                case "4": show(patients); break;
                case "5": show(doctors); break;
                case "6": show(appointments); break;
                case "7": markPaid(); break;
                case "8": showUnpaid(); break;
                case "9": System.out.println("Bye!"); return;
                default: System.out.println("Wrong choice, try again.");
            }
        }
    }

    static void seedData() {
        Doctor d1 = new Doctor("Sara Ahmed", "Cardiologist", 2000, "101");
        Doctor d2 = new Doctor("Usman Raza", "Dentist", 1500, "102");
        Doctor d3 = new Doctor("Hina Malik", "Pediatrician", 1200, "103");
        doctors.add(d1);
        doctors.add(d2);
        doctors.add(d3);

        Patient p1 = new Patient("Ali Khan", 35, "03001234567", "Heart pain", "House 12, Block A");
        Patient p2 = new Patient("Fatima Noor", 8, "03219876543", "Fever", "Flat 4, Green Street");
        Patient p3 = new Patient("Bilal Shah", 50, "03331112222", "Tooth pain", "Plot 7, Main Road");
        patients.add(p1);
        patients.add(p2);
        patients.add(p3);

        appointments.add(new Appointment(p1, d1, "20-11-2026", "10:00 AM"));
        appointments.add(new Appointment(p2, d3, "20-11-2026", "11:30 AM"));
        appointments.add(new Appointment(p3, d2, "21-11-2026", "09:00 AM"));

        p2.paid = true;
    }

    static void addPatient() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Contact No: ");
        String contact = sc.nextLine();
        System.out.print("Disease: ");
        String disease = sc.nextLine();
        System.out.print("Billing Address: ");
        String address = sc.nextLine();

        Patient p = new Patient(name, age, contact, disease, address);
        patients.add(p);
        System.out.println("Patient added. ID: " + p.id);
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

    static void bookAppointment() {
        System.out.print("Patient ID: ");
        Patient p = findPatient(sc.nextLine());
        if (p == null) { System.out.println("Patient not found."); return; }

        System.out.print("Doctor ID: ");
        Doctor d = findDoctor(sc.nextLine());
        if (d == null) { System.out.println("Doctor not found."); return; }

        System.out.print("Date (dd-mm-yyyy): ");
        String date = sc.nextLine();
        System.out.print("Time (e.g. 10:30 AM): ");
        String time = sc.nextLine();

        for (Appointment a : appointments) {
            if (a.doctor == d && a.date.equals(date) && a.time.equalsIgnoreCase(time)) {
                System.out.println("Doctor is busy at that time.");
                return;
            }
        }

        appointments.add(new Appointment(p, d, date, time));
        System.out.println("Appointment booked. Fee due: " + d.fee);
    }

    static void markPaid() {
        System.out.print("Patient ID: ");
        Patient p = findPatient(sc.nextLine());
        if (p == null) { System.out.println("Patient not found."); return; }
        p.paid = true;
        System.out.println(p.name + " has paid.");
    }

    static void showUnpaid() {
        boolean any = false;
        for (Patient p : patients) {
            if (!p.paid) { System.out.println(p); any = true; }
        }
        if (!any) System.out.println("No unpaid bills.");
    }

    static Patient findPatient(String id) {
        for (Patient p : patients) if (p.id.equalsIgnoreCase(id)) return p;
        return null;
    }

    static Doctor findDoctor(String id) {
        for (Doctor d : doctors) if (d.id.equalsIgnoreCase(id)) return d;
        return null;
    }

    static void show(List<?> list) {
        if (list.isEmpty()) System.out.println("Nothing to show yet.");
        for (Object o : list) System.out.println(o);
    }
}
