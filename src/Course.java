class Course {

    private String courseName;
    private int duration;
    private int credits;
    private String level;

    public Course(String courseName, int duration, int credits, String level) {
        this.courseName = courseName;
        this.duration = duration;
        this.credits = credits;
        this.level = level;
    }

    public void showCourse() {
        System.out.println("Course: " + courseName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Credits: " + credits);
        System.out.println("Level: " + level);
    }

    public int totalHours() {
        return duration * 12;
    }
}
