import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

// Represents one patient
class Patient {
    private int id;
    private String name;
    private int age;
    private boolean emergency;
    private int arrivalOrder;

    public Patient(int id, String name, int age, boolean emergency, int arrivalOrder) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.emergency = emergency;
        this.arrivalOrder = arrivalOrder;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean isEmergency() {
        return emergency;
    }

    public int getArrivalOrder() {
        return arrivalOrder;
    }

    public void displayPatient() {
        System.out.println(
            "ID: " + id
            + " | Name: " + name
            + " | Age: " + age
            + " | Type: " + (emergency ? "EMERGENCY" : "Regular")
        );
    }
}

// Manages the waiting queue
class HospitalQueue {
    // FIFO queue: first patient registered is normally called first
    private Queue<Patient> patients = new LinkedList<>();

    // PriorityQueue: emergencies come first, then earlier arrivals
    private PriorityQueue<Patient> priorityPatients = new PriorityQueue<>(
        (a, b) -> {
            if (a.isEmergency() != b.isEmergency()) {
                return a.isEmergency() ? -1 : 1;
            }
            return Integer.compare(a.getArrivalOrder(), b.getArrivalOrder());
        }
    );

    private List<Patient> calledPatients = new ArrayList<>();
    private int arrivalSequence = 0;

    // Register a patient
    public void registerPatient(Patient patient) {
        if (searchPatient(patient.getId()) != null) {
            System.out.println("Patient ID already exists.");
            return;
        }

        patients.offer(patient);
        priorityPatients.offer(patient);
        System.out.println("Patient registered successfully.");
    }

    public int nextArrivalOrder() {
        arrivalSequence++;
        return arrivalSequence;
    }

    // Display all waiting patients in FIFO arrival order
    public void displayQueue() {
        if (patients.isEmpty()) {
            System.out.println("No patients are waiting.");
            return;
        }

        System.out.println("\nPatients waiting for their turn (FIFO order):");

        for (Patient patient : patients) {
            patient.displayPatient();
        }
    }

    // Find a patient by ID using linear search
    public Patient searchPatient(int id) {
        for (Patient patient : patients) {
            if (patient.getId() == id) {
                return patient;
            }
        }

        return null;
    }

    // Call the next patient (FIFO)
    public void callNextPatient() {
        Patient patient = patients.poll();

        if (patient == null) {
            System.out.println("No patients are waiting.");
            return;
        }

        priorityPatients.remove(patient);
        calledPatients.add(patient);
        System.out.println("Calling the next patient (FIFO):");
        patient.displayPatient();
    }

    // Peek at the next patient without removing them
    public void peekNextPatient() {
        Patient patient = patients.peek();

        if (patient == null) {
            System.out.println("No patients are waiting.");
        } else {
            System.out.println("Next patient in FIFO queue:");
            patient.displayPatient();
        }
    }

    // Remove a waiting patient by ID (for example, if they leave)
    public void removePatientById(int id) {
        Iterator<Patient> iterator = patients.iterator();

        while (iterator.hasNext()) {
            Patient patient = iterator.next();
            if (patient.getId() == id) {
                iterator.remove();
                priorityPatients.remove(patient);
                System.out.println("Patient removed from the waiting queue:");
                patient.displayPatient();
                return;
            }
        }

        System.out.println("Patient not found in the waiting queue.");
    }

    // Call the next patient using triage: emergency first, then arrival order
    public void callNextPriorityPatient() {
        Patient patient = priorityPatients.poll();

        if (patient == null) {
            System.out.println("No patients are waiting.");
            return;
        }

        patients.remove(patient);
        calledPatients.add(patient);
        System.out.println("Calling the next patient (priority / triage):");
        patient.displayPatient();
    }

    public void displayCalledPatients() {
        if (calledPatients.isEmpty()) {
            System.out.println("No patients have been called yet.");
            return;
        }

        System.out.println("\nCalled patients history:");
        for (Patient patient : calledPatients) {
            patient.displayPatient();
        }
    }

    // Count waiting patients
    public void showWaitingCount() {
        System.out.println(
            "Number of waiting patients: " + patients.size()
        );
    }
}

// Main application
public class HospitalPatientQueueSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalQueue hospital = new HospitalQueue();

        while (true) {
            System.out.println("\n--- Hospital Patient Queue ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Display Waiting Queue");
            System.out.println("3. Call Next Patient (FIFO)");
            System.out.println("4. Search Patient");
            System.out.println("5. Show Waiting Count");
            System.out.println("6. Peek Next Patient");
            System.out.println("7. Remove Patient by ID");
            System.out.println("8. Call Next Priority Patient");
            System.out.println("9. View Called Patients");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            Integer choice = readInteger(sc);
            if (choice == null) {
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter patient ID: ");
                    Integer id = readInteger(sc);
                    if (id == null) {
                        break;
                    }

                    System.out.print("Enter patient name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter patient age: ");
                    Integer age = readInteger(sc);
                    if (age == null) {
                        break;
                    }

                    System.out.print("Emergency case? (y/n): ");
                    boolean emergency = sc.nextLine().trim().equalsIgnoreCase("y");

                    if (id <= 0 || age < 0 || age > 130
                            || name.trim().isEmpty()) {
                        System.out.println("Invalid patient details.");
                    } else {
                        hospital.registerPatient(
                            new Patient(
                                id,
                                name.trim(),
                                age,
                                emergency,
                                hospital.nextArrivalOrder()
                            )
                        );
                    }
                    break;

                case 2:
                    hospital.displayQueue();
                    break;

                case 3:
                    hospital.callNextPatient();
                    break;

                case 4:
                    System.out.print("Enter patient ID to search: ");
                    Integer searchId = readInteger(sc);
                    if (searchId == null) {
                        break;
                    }

                    Patient found = hospital.searchPatient(searchId);

                    if (found != null) {
                        System.out.println("Patient found:");
                        found.displayPatient();
                    } else {
                        System.out.println(
                            "Patient not found in the waiting queue."
                        );
                    }
                    break;

                case 5:
                    hospital.showWaitingCount();
                    break;

                case 6:
                    hospital.peekNextPatient();
                    break;

                case 7:
                    System.out.print("Enter patient ID to remove: ");
                    Integer removeId = readInteger(sc);
                    if (removeId == null) {
                        break;
                    }
                    hospital.removePatientById(removeId);
                    break;

                case 8:
                    hospital.callNextPriorityPatient();
                    break;

                case 9:
                    hospital.displayCalledPatients();
                    break;

                case 10:
                    System.out.println("Exiting the application.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static Integer readInteger(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return null;
        }
    }
}
