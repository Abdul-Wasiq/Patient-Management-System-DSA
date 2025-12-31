import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        PatientManager manager = new PatientManager();

        while (true) {
            String menu = "--- PATIENT MANAGEMENT SYSTEM ---\n" +
                    "1. Add Patient\n" +
                    "2. View All (Console)\n" +
                    "3. Search (BST)\n" +
                    "4. Sort by Age\n" +
                    "5. Delete Patient\n" +
                    "6. Undo Last Delete\n" +
                    "7. Call Next Patient (Queue)\n"+
                    "8. Exit\n\n" +
                    "Select an option:";

            String choiceInput = JOptionPane.showInputDialog(null, menu, "Hospital System", JOptionPane.PLAIN_MESSAGE);

            if (choiceInput == null) break;

            int choice;
            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid number!");
                continue;
            }

            switch (choice) {
                case 1:
                    int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Registration ID:"));
                    String name = JOptionPane.showInputDialog("Enter Patient Name:");
                    int age = Integer.parseInt(JOptionPane.showInputDialog("Enter Age:"));
                    int severity = Integer.parseInt(JOptionPane.showInputDialog("Enter Severity (1-5):"));

                    manager.addPatient(id, name, age, severity);
                    // Automatically add to waiting queue when registered
                    manager.addToWaitingRoom(manager.patientList.getLast());
                    JOptionPane.showMessageDialog(null, "Patient added to System and Waiting Queue!");
                    break;

                case 2:
                    ViewPatient.displayAll(manager.patientList);
                    JOptionPane.showMessageDialog(null, "Records printed to the console table.");
                    break;

                case 3:
                    int searchId = Integer.parseInt(JOptionPane.showInputDialog("Enter ID to search in BST:"));
                    Patient found = manager.searchBST(manager.bstRoot, searchId);
                    if (found != null) {
                        JOptionPane.showMessageDialog(null, "Found: " + found.toString());
                    } else {
                        JOptionPane.showMessageDialog(null, "Patient not found.");
                    }
                    break;

                case 4:
                    Sort.sortByAge(manager.patientList);
                    JOptionPane.showMessageDialog(null, "Sorted by Severity in Console.");
                    break;

                case 5:
                    int delId = Integer.parseInt(JOptionPane.showInputDialog("Enter ID to delete:"));
                    manager.deletePatient(delId);
                    JOptionPane.showMessageDialog(null, "Deletion complete.");
                    break;

                case 6:
                    manager.undoDelete();
                    JOptionPane.showMessageDialog(null, "Recovery Successful!");
                    break;

                case 7:
                    manager.callNextPatient();
                    break;

                case 8:
                    JOptionPane.showMessageDialog(null, "Exiting... Goodbye!");
                    System.exit(0);
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Invalid choice! Choose 1-8.");
            }
        }
    }
}