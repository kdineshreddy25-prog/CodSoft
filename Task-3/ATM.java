import java.util.*;


interface user {
    public void withdrawing(int amount);
    public void depositing(int amount);
    public void checkBalance();
}

class bankAccount
{
    int balance = 100000;
    
    public int getBalance()
    {
        return balance;
    }
    public void setBalance(int balance)
    {
        this.balance = balance;
    }
}

class execution extends bankAccount implements user
{
    Scanner s = new Scanner(System.in);
    
    public void withdrawing(int amount)
    {
        if(amount>balance)
        {
            System.out.println("Insuffucient funds");
        }
        else if(amount<=0)
        {
            System.out.println("Invalid amount");
        }
        else {
            balance = balance - amount;
            System.out.println("Your balacne in account is "+balance);
        }
    }
    public void depositing(int amount)
    {
        if(amount==0)
        {
            System.out.println("Enter amount which is greater than 0.");
        }
        else 
        {
            balance = balance + amount;
            System.out.println(balance);
        }
    }
    public void checkBalance()
    {
        System.out.println("Your current balance is "+balance);
    }
    
}


public class ATM
{
	public static void main(String[] args) 
	{
		Scanner s = new Scanner(System.in);
		execution atm = new execution();
		
		while (true) {
            System.out.println("ATM");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            int choice = s.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter amount to withdraw: ");
                    int w = s.nextInt();
                    atm.withdrawing(w);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    int d = s.nextInt();
                    atm.depositing(d);
                    break;

                case 3:
                    atm.checkBalance();
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM!");
                    s.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
	}
}


