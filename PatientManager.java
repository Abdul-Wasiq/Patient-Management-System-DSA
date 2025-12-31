import java.util.*;
import javax.swing.JOptionPane; // ADD THIS LINE

public class PatientManager {
    public LinkedList<Patient> patientList = new LinkedList<>();
    public Stack<Patient> undoStack = new Stack<>();
    public BSTNode bstRoot = null;

    private BSTNode insertBST(BSTNode currentRoot, Patient newPatient) {
        if (currentRoot == null) {
            return new BSTNode(newPatient);
        }

        int currentId = currentRoot.patient.regNumber;
        int newId = newPatient.regNumber;

        if (newId < currentId) {
            currentRoot.left = insertBST(currentRoot.left, newPatient);
        }
        else if (newId > currentId) {
            currentRoot.right = insertBST(currentRoot.right, newPatient);
        }

        return currentRoot;
    }

    public void addPatient(int id, String name, int age, int severity) {
        Patient newPatient = new Patient(id, name, age, severity);
        patientList.add(newPatient);
        bstRoot = insertBST(bstRoot, newPatient);
        System.out.println("Patient added successfully!");
    }

    public void deletePatient(int targetRegNum) {
        Iterator<Patient> patientIterator = patientList.iterator();
        boolean found = false;

        while (patientIterator.hasNext()) {
            Patient currentPatient = patientIterator.next();

            if (currentPatient.regNumber == targetRegNum) {
                undoStack.push(currentPatient);

                patientIterator.remove();

                System.out.println("Success: Patient with ID " + targetRegNum + " has been removed.");
                System.out.println("Note: This record has been moved to the Undo Stack.");

                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("Error: No patient found with Registration Number: " + targetRegNum);
        }
    }

    public Patient searchBST(BSTNode currentNode, int targetId) {
        if (currentNode == null) {
            System.out.println("Search Update: Reached the end of a branch. ID not found.");
            return null;
        }

        if (currentNode.patient.regNumber == targetId) {
            System.out.println("Search Update: Patient found in the tree!");
            return currentNode.patient;
        }

        if (targetId < currentNode.patient.regNumber) {
            System.out.println("ID " + targetId + " is smaller than " + currentNode.patient.regNumber + ", moving LEFT.");
            return searchBST(currentNode.left, targetId);
        }
        else {
            System.out.println("ID " + targetId + " is larger than " + currentNode.patient.regNumber + ", moving RIGHT.");
            return searchBST(currentNode.right, targetId);
        }
    }

    Queue<Patient> waitingRoom = new LinkedList<>();

    public void addToWaitingRoom(Patient p) {
        waitingRoom.add(p);
    }

    public void callNextPatient() {
        Patient p = waitingRoom.poll();
        if (p != null) {
            JOptionPane.showMessageDialog(null, "Calling Patient: " + p.name);
        }
    }

    public void undoDelete() {
        if (!undoStack.isEmpty()) {
            Patient recoveredPatient = undoStack.pop();

            patientList.add(recoveredPatient);

            System.out.println("Undo Successful: Patient " + recoveredPatient.name + " restored.");
        } else {
            System.out.println("Nothing to undo. The stack is empty!");
        }
    }
}


class BSTNode {
    Patient patient;
    BSTNode left, right;
    BSTNode(Patient p) { this.patient = p; }
}