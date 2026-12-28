public class Student {

    Student() {
        System.out.println("No Argument Constructor");
    }

    Student(int age) {
        System.out.println("Age: " + age);
    }

    Student(String name) {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student(18);
        Student s3 = new Student("Yadnesh");
    }
}