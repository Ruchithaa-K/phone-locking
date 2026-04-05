package project1;

import java.util.Scanner;

public class MainApp {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Password obj=new Password();
		System.out.println("Welcome");
		while(true)
		{
			System.out.println("1.Lock\n2.Unlock\n3.Exit");
			System.out.println("Enter your choice");
			int ch=sc.nextInt();
			switch(ch)
			{
				case 1: System.out.println("Enter password");
						String input=sc.next();
						
						boolean ans=obj.setPassword(input);
						while(ans == false)
						{
						    System.out.println("Re-enter password:");
						    input = sc.next();  
						    ans = obj.setPassword(input);
						}
						break;
				case 2: System.out.println("Enter password");
						String passwordinput=sc.next();
						obj.unlock(passwordinput);
						break;
				case 3: System.out.println("Thankyou");
						System.exit(0);
 
			}
		}
	}
}
