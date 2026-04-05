package project1;
//import java.util.Scanner;
public class Password {
	private String lock;
	public Password() {
	}
	public boolean setPassword(String input)
	{
		if(input.length()>=6 && input.matches(".*[A-Z].*")
				&&input.matches(".*\\d.*") &&input.matches(".*[a-z].*"))
		{
			this.lock=input;
			System.out.println("Password created");
			return true;
		}
			System.out.println("Password Should contains atleast 6 characters\n"
					+ "Password Should contains atleast One UpperCase\n" +
					"Password Should contains atleast One LowerCase\n"+
					"Password Should contains atleast One Digit\n");
			return false;
		
	}
	public void unlock(String input)
	{
		if(lock==null)
		return;
		if(input.equals(lock))
			System.out.println("phone unlocked");
		else
			System.out.println("Wrong password");
		
	}
	
}
