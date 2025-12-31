public class Patient {
    int regNumber;
    String name;
    int age;
    int severity; // 1-5 (5 being highest)

    public Patient(int regNumber, String name, int age, int severity) {
        this.regNumber = regNumber;
        this.name = name;
        this.age = age;
        this.severity = severity;
    }

    @Override
    public String toString() {
        return "ID: " + regNumber + " | Name: " + name + " | Age: " + age + " | Severity: " + severity;
    }
}