import java.util.Scanner;
class BankAccount
 {
	static int nextAccountNo = 100;
	String holderName;
    int accNo;
    double balance;
    // Create Account
    void createBankAccount(String n, double b)
	{
		nextAccountNo++;
		this.holderName = n;
		this.accNo = nextAccountNo;
		this.balance = b;
	}
    // Deposit Money
    void deposit(double amount)
	{
        balance = balance + amount;
        System.out.println("Amount Deposited Successfully.");
    }
    // Withdraw Money
    void withdraw(double amount)
	{
    if (balance == 2000)
    {
        System.out.println("Withdrawal not possible!");
        System.out.println("Minimum balance of 2000 must be maintained.");
    }
    else if ((2000 + amount) <= balance)
    {
        balance = balance - amount;

        System.out.println("Withdrawal Successful.");
        System.out.println("Remaining Balance: " + balance);
    }
    else if ((2000 + amount) > balance)
    {
        double maxWithdraw = balance - 2000;

        System.out.println("Insufficient Balance!");

        System.out.println("You can withdraw maximum: "+ maxWithdraw);
    }
}
    // Display Account Details
    void display()
	{
        System.out.println("\n===== ACCOUNT DETAILS =====");
        System.out.println("Account Holder Name : " + holderName);
        System.out.println("Account Number      : " + accNo);
        System.out.println("Current Balance     : " + balance);
    }
}
public class Bankingfinalproject1
{
    public static void main(String args []) 
	{
		int totac = 0;
        Scanner sc = new Scanner(System.in);
        BankAccount[] obj = new BankAccount[5];
        int choice;
        do
		{
            System.out.println("\n========== BANK MENU ==========");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Display Account Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice)
			{
                case 1:
					if (totac < 5)
					{
						sc.nextLine(); // Clear Buffer
						System.out.print("Enter Account Holder Name: ");
						String holderName = sc.nextLine();
						double balance;
						System.out.print("Enter Initial Balance: ");
						balance = sc.nextDouble();
						if (balance < 2000)
						{
							System.out.println("Initial balance should be at least 2000");
							
						}
						else
						{
						obj[totac] = new BankAccount();
						obj[totac].createBankAccount(holderName, balance);    
						System.out.println("Account Created Successfully.");
						System.out.println("Your Account no is: "+obj[totac].accNo);
						totac++;
						}
					}
					else
					{
						System.out.print("Something Went wrong, Unable to create New Account");
					}
					break;
                case 2:
					System.out.print("Enter Account No: ");
					int depositAccNo = sc.nextInt();
					for (int i = 0; i < totac; i++)
					{
						if (obj[i].accNo == depositAccNo)
						{
							System.out.print("Enter Amount to Deposit: ");
							double depositAmount = sc.nextDouble();
							obj[i].deposit(depositAmount);
							break;
						}
						else
						{
							System.out.println("Invalid Account No");
						}
					}
					break;
                case 3:
					System.out.print("Enter Account Number: ");
                    int withdrawAccNo = sc.nextInt();
					for (int i =0; i< totac; i++)
					{
						if (obj[i].accNo == withdrawAccNo)
						{
							double withdrawAmount;
							
							System.out.print("Enter Amount to Withdraw: ");
							withdrawAmount = sc.nextDouble();
							if ((obj[i].balance - withdrawAmount) < 2000)
							{
								System.out.println("Minimum balance of 2000 must be maintained!");
								System.out.println("Please enter a valid amount again.");
							}
							obj[i].withdraw(withdrawAmount);
							break;
						}
						else
						{
							System.out.println("Invalid Account No");
						}
					}
					break;
                case 4:
				{	System.out.println("Enter The Account No: ");
					int searchaccNo = sc.nextInt();
					
					
					for (int i = 0; i < totac; i++)
					{
						if (obj[i].accNo == searchaccNo)
						{
							obj[i].display();
							break;
						}
					}
					break;
				}
				case 5:
                    System.out.println("Thank You for Using Banking System.");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 5);
        sc.close();
    }
}
