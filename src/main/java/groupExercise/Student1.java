package groupExercise;

public class Student1 extends Person{
    public static void main(String[] args) {
        Student1 student1 = new Student1();
        student1.name = "James";
        student1.course = "Chemistry";
        student1.id = 67890;

        student1.takeCourse();
    }
}
