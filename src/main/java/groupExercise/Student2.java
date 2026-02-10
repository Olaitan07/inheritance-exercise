package groupExercise;

public class Student2 extends Person{
    public static void main(String[] args) {
        Student2 student2 = new Student2();
        student2.name = "Alice";
        student2.course = "Mathematics";
        student2.id = 12345;

        student2.takeCourse();
    }
}
