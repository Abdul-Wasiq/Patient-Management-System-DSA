import java.util.LinkedList;

public class ViewPatient {
    public static void displayAll(LinkedList<Patient> list) {
        if (list.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.println("\n--- Current Patient Records ---");
        for (Patient p : list) {
            System.out.println(p);
        }
    }
}
