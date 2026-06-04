public class Student {
    String name;
    Integer age;

    public Student(String studentName, Integer studentAge) {
        this.name = studentName;
        this.age = studentAge;
    }

    public void displayInfo() {
        System.out.println("Name :" + name);
        System.out.print("Age :" + age);
    }
}
