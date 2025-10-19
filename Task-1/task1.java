import java.util.*;

public class task1
{
	public static void main(String[] args) {
	    Scanner s = new Scanner(System.in);

		int randomNum = (int)(Math.random() * 100)+1;
		int limit  = 10;
		int attempts = 0;
		boolean found = false;
		
		for(int i =0;i<limit;i++)
		{
		    int input = s.nextInt();
		    attempts++;
		    
		    if(input==randomNum)
		    {
		        System.out.println("You predicted the number correctly.");
		        found = true;
		        break;
		    }
		    
		    else if(input>randomNum)
		    {
		        System.out.println("You predicted number is too high");
		    } 
		    
		    else 
		    {
		        System.out.println("You predicted number is too low");
		    }
		}
		if(!found)
		{
		    System.out.println("You used all the attempts to guess but not guessed correclty.");
		} 
		else 
		{
		    int score = (int)(((double)(limit - attempts + 1) / limit) * 100);
		    System.out.println("Your predicted score is "+score);
		}
		
	}
}
