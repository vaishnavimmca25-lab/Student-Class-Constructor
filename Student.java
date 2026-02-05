class Student {
    String name;
    int rollNo;
    String branch;
    Student(String Name, int RollNo, String Branch) {
        this.name = Name;
        this.rollNo = RollNo;
        this.branch = Branch;

    }
    void displayDetails() {
        System.out.println("Student Name:" + name);
        System.out.println("Roll Number:" + rollNo);
        System.out.println("Branch:" + branch);

    }
}
class Test {
    public static void main(String[] args) {
        Student S1 = new Student("Krishna", 303261, "MCA");
        S1.displayDetails();
    }
}