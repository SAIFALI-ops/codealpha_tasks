


import java.util.*;

class GradeCal {

    void avgGrade(int[] grades) {
        int sum = 0;

        for (int grade : grades) {
            sum += grade;
        }

        double avgGrade = (double) sum / grades.length;
        System.out.println("The average grade in the class: " + avgGrade);
    }

    void maxGrade(String[] names, int[] grades) {
        int max = grades[0];
        int index = 0;

        for (int i = 1; i < grades.length; i++) {
            if (grades[i] > max) {
                max = grades[i];
                index = i;
            }
        }

        System.out.println("The highest grade achieved by: "
                + names[index] + " is " + max);
    }

    void minGrade(String[] names, int[] grades) {
        int min = grades[0];
        int index = 0;

        for (int i = 1; i < grades.length; i++) {
            if (grades[i] < min) {
                min = grades[i];
                index = i;
            }
        }

        System.out.println("The lowest grade achieved by: "
                + names[index] + " is " + min);
    }
}

public class GradeTracker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GradeCal gd = new GradeCal();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        String[] names = new String[n];
        int[] grades = new int[n];

        System.out.println("Enter the names of students:");
        for (int i = 0; i < n; i++) {
            names[i] = sc.nextLine();
        }

        System.out.println("Enter the grades for each student:");
        for (int i = 0; i < n; i++) {
            grades[i] = sc.nextInt();
        }

        System.out.println();

        gd.avgGrade(grades);
        gd.maxGrade(names, grades);
        gd.minGrade(names, grades);

        System.out.println("\nGrades of students in the class:");
        for (int i = 0; i < n; i++) {
            System.out.println(names[i] + " : " + grades[i]);
        }

        sc.close();
    }
}