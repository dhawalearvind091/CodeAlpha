import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker 
{ 
    static class Student 
	{
        String name;
        int marks;

        Student(String name, int marks) 
		{
            this.name = name;
            this.marks = marks;
        }
    }

    public static void main(String[] args)
	{

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++)
		{
            System.out.println("\nEnter details for Student " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            students.add(new Student(name, marks));
        }

        int total = 0;
        int highest = students.get(0).marks;
        int lowest = students.get(0).marks;

        for (Student s : students) 
		{
            total += s.marks;
            if (s.marks > highest) highest = s.marks;
            if (s.marks < lowest) lowest = s.marks;
        }

        double average = (double) total / n;

        System.out.println("\n===== Student Summary Report =====");
        for (Student s : students)
		{
            System.out.println(s.name + "\t" + s.marks);
        }

        System.out.println("\nAverage Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks : " + lowest);

        sc.close();
    }
}
