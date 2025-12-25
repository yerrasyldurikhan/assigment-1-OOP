class Student {

    private String name;
    private int age;
    private String id;
    private double gpa;

    // Конструктор
    public Student(String name, int age, String id, double gpa) {
        this.name = name;
        this.age = age;
        this.id = id;
        this.gpa = gpa;
    }

    // Метод 1
    public void displayInfo() {
        System.out.println("Student name: " + name);
        System.out.println("Age: " + age);
        System.out.println("ID: " + id);
        System.out.println("GPA: " + gpa);
    }

    // Метод 2
    public boolean isExcellent() {
        return gpa >= 3.5;
    }
}
