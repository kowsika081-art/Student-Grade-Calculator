import java.util.Scanner;

public class Student {

    String name;
    int subjects;
    int marks[];

    public void getDetails() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Number of Subjects: ");
        subjects = sc.nextInt();

        marks = new int[subjects];

        for(int i=0; i<subjects; i++) {

            System.out.print("Enter Mark for Subject " + (i+1) + ": ");
            marks[i] = sc.nextInt();
        }
    }
}