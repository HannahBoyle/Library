package library;
import java.util.Scanner;

public class library 
{
	public static void main(String[] args)
	{
		Scanner input = new Scanner(System.in);
		
		System.out.println("Welcome to Hannah's library system");
		System.out.println("Select from the following options: ");
		
		//create an object of the book class
		Books ob = new Books();
		int choice;
		int searchChoice;
		
		// creating the menu 
		do 
		{
			ob.displayMenu();
			choice = input.nextInt();
			
			//switch cases
			switch (choice)
			{
			case 1:
				Book b = new Book();
				ob.addBook(b);
				break;
				
			case 2:
				System.out.println("press 1 to search with a book serial number");
				System.out.println("press 2 to search with the author's name");
				searchChoice = input.nextInt();
				
				switch (searchChoice)
				{
				case 1:
					ob.searchBySerialNumber();
					break;
					
				case 2:
					ob.searchByAuthorName();
				}
				break;
				
			case 3: 
				ob.showAllBooks();
				break;
				
			default:
				System.out.println("enter a number between 0 and 8");
			}
		}
		
		while (choice != 0);
		input.close();
	}
}
