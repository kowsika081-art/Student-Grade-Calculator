public class GradeCalculator {

    public void calculate(Student s) {

        int total = 0;

        for (int i = 0; i < s.subjects; i++) {
            total += s.marks[i];
        }

        double average = (double) total / s.subjects;

        String grade;

        if (average >= 90)
            grade = "A+";
        else if (average >= 80)
            grade = "A";
        else if (average >= 70)
            grade = "B";
        else if (average >= 60)
            grade = "C";
        else if (average >= 50)
            grade = "D";
        else
            grade = "F";

        System.out.println("\n========== RESULT ==========");
        System.out.println("Student Name : " + s.name);
        System.out.println("Total Marks  : " + total);
        System.out.printf("Average      : %.2f\n", average);
        System.out.println("Grade        : " + grade);
    }
}