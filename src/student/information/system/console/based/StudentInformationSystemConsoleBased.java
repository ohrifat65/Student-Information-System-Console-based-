package student.information.system.console.based;

class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Rifat", "CSE", 2025);
        Student s2 = new Student("Nusrat", "EEE", 2024);

        s1.displayInfo();
        s2.displayInfo();
    }
}

class Student {
    String name;
    String department;
    int passingYear;

    Student(String name, String department, int passingYear) {
        this.name = name;
        this.department = department;
        this.passingYear = passingYear;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Passing Year: " + passingYear);
        System.out.println("-------------------------");
    }
}
