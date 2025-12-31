import java.util.*;
public class Sort {
    public static void sortByAge(LinkedList<Patient> list) {
        Collections.sort(list, new Comparator<Patient>() {

            @Override
            public int compare(Patient p1, Patient p2) {
                if (p1.age > p2.age) {
                    return 1;
                }
                else if (p1.age < p2.age) {
                    return -1;
                }
                else {
                    return 0;
                }
            }
        });

        System.out.println(">>> System: Sorting Complete. (Youngest to Oldest)");
    }

    public static void sortBySeverity(LinkedList<Patient> list) {

        Collections.sort(list, new Comparator<Patient>() {

            @Override
            public int compare(Patient p1, Patient p2) {
                if (p1.severity < p2.severity) {
                    return 1;
                }
                else if (p1.severity > p2.severity) {
                    return -1;
                }
                else {
                    return 0;
                }
            }
        });

        System.out.println(">>> System: Sorting Complete. (Critical Cases First)");
    }

    public static void sortByName(LinkedList<Patient> list) {

        Collections.sort(list, new Comparator<Patient>() {

            @Override
            public int compare(Patient p1, Patient p2) {
                return p1.name.compareToIgnoreCase(p2.name);
            }
        });

        System.out.println(">>> System: Sorting Complete. (A-Z)");
    }
}