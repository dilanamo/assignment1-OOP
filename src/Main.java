public class Main {

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int sum = 0;
        for (Student s : arr) {
            if (s != null) {
                sum += s.getCredits();
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aigerim", "250001", "Software Engineering");
        Student s2 = new Student("Timur", "250002", "Computer Science");
        Student s3 = new Student("Dana", "250003", "Information Systems");
        Student s4 = new Student("Ali", "250004", "Data Science");
        Student s5 = new Student("Aruzhan", "250005", "Cybersecurity");

        s1.updateGPA(3.7);
        s1.addCredits(20);

        s2.updateGPA(3.1);
        s2.addCredits(25);

        s3.updateGPA(3.9);
        s3.addCredits(18);

        s4.updateGPA(2.9);
        s4.addCredits(15);

        s5.updateGPA(3.6);
        s5.addCredits(22);

        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("--- Students ---");
        for (Student s : students) {
            System.out.println(s);
        }

        Course course = new Course("Object-Oriented Programming", "Askar Khaimuldin", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n--- Course Info ---");
        System.out.println(course);
        System.out.println("Average GPA: " + course.courseAverageGPA());
        System.out.println("Highest credit student: " + course.highestCreditStudent());

        System.out.println("\n--- Array Calculations ---");
        System.out.println("Top GPA student: " + getTopStudent(students));
        System.out.println("Honors count (GPA >= 3.5): " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }
}
