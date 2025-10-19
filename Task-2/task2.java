import java.util.*;

public class task2
{
    public static char grading(int averagePercantege)
    {
        if(averagePercantege>90)
        {
            return 'A';
        }
        else if(averagePercantege>=81 && averagePercantege<=90)
        {
            return 'B';
        }
        else if(averagePercantege>=71 && averagePercantege<=80)
        {
            return 'C';
        }
         else if(averagePercantege>=61 && averagePercantege<=70)
        {
            return 'D';
        } else if(averagePercantege>=51 && averagePercantege<=60)
        {
            return 'E';
        }
        else {
            return 'F';
        }
    }
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of subjects :");
		int numberOfSubjects = s.nextInt();
		
		// Taking the marks as input and storing it in array 
        System.out.println("Enter the student marks :");
		int[] marks = new int[numberOfSubjects];
		for(int i = 0;i<numberOfSubjects;i++)
		{
		    marks[i] = s.nextInt();
		}
		
		// Suming up the marks 
		int sum = 0;
		for(int i = 0;i<marks.length;i++)
		{
		    sum += marks[i];
		}
		
		int averagePercantege = (int)((double)(sum/numberOfSubjects));
        char grade = grading(averagePercantege);
        display(sum,averagePercantege,grade);
	}
    public static void display(int sum,int averagePercantege,char grade) 
    {
        System.out.println("Student Total marks analysis");
        System.out.println("Total marks obtained by student :"+sum);
        System.out.println("Average percentage obtained by the student :"+averagePercantege);
        System.out.println("Grade accuried by the student is :"+grade);

    }
}
