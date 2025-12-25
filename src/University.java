public class University {

    public static void main(String[] args) {

        Student student = new Student("yerrasyl", 17, "253221", 2.7);
        Course course = new Course("Object-Oriented Programming", 4, 5, "Advanced");
        Teacher teacher = new Teacher("Syrym Sabyrzhan", "Java", 2);

        student.displayInfo();
        System.out.println("Excellent student: " + student.isExcellent());

        System.out.println();
        course.showCourse();
        System.out.println("Total hours: " + course.totalHours());

        System.out.println();
        teacher.showTeacher();
    }
}
