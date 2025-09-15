public class Student {
    String name;
    int grade;
    boolean isGraduating;

    public Student(String name, int grade, boolean isGraduating) {
        this.name = name;
        this.grade = grade;
        this.isGraduating = isGraduating;
    }

    public void printDetails() {
        System.out.println("Ad: " + name);
        System.out.println("Sinif: " + grade);
        System.out.println("Məzun olur: " + (isGraduating ? "Bəli" : "Xeyr"));
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grade=" + grade +
                ", isGraduating=" + isGraduating +
                '}';
    }
}

