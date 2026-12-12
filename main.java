public class person {
    private int age;
    private String name;

    public person(int age, String name) {
        this.age = age;
        this.name = name;
    }
    public int get_age() {
        return this.age;
    }
    public String get_name() {
        return this.name;
    }
}

class Student extends person {
    private String major;

    public Student(int age, String name, String major) {
        super(age, name);
        this.major = major;
    }
    public String get_major() {
        return this.major;
    }
}

class main {
    public static void main(String[] args) {
        Student student = new Student(21, "Aneek", "Marketing");
        System.out.println("The student's age is: " + student.get_age());
        System.out.println("The student's name is: " + student.get_name());
        System.out.println("The student's major is: " + student.get_major());
    }
}