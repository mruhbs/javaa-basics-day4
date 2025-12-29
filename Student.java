
import java.util.Scanner;

public class Student {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = 3, sum = 0, top = 0;
        String[] name = new String[n];
        int[] marks = new int[n];

        // Input
        for (int i = 0; i < n; i++) {
            System.out.print("Name: ");
            name[i] = sc.next();
            System.out.print("Marks: ");
            marks[i] = sc.nextInt();
            sum += marks[i];
        }

        // Topper
        for (int i = 1; i < n; i++)
            if (marks[i] > marks[top])
                top = i;
        System.out.println("Topper: " + name[top]);

        // Marks > 75
        System.out.println("Marks > 75:");
        for (int i = 0; i < n; i++)
            if (marks[i] > 75)
                System.out.println(name[i] + " " + marks[i]);

        // Search
        System.out.print("Search name: ");
        String s = sc.next();
        for (int i = 0; i < n; i++)
            if (name[i].equals(s))
                System.out.println(name[i] + " " + marks[i]);

        // Average
        System.out.println("Average: " + (sum / n));

        // Sort
        for (int i = 0; i < n - 1; i++)
            for (int j = i + 1; j < n; j++)
                if (marks[i] > marks[j]) {
                    int t = marks[i];
                    marks[i] = marks[j];
                    marks[j] = t;
                    String tn = name[i];
                    name[i] = name[j];
                    name[j] = tn;
                }

        System.out.println("Sorted List:");
        for (int i = 0; i < n; i++)
            System.out.println(name[i] + " " + marks[i]);
    }
}