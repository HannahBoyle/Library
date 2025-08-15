package library;
import java.util.Scanner;

public class Books 
{
	Book theBooks[] = new Book[50];
	public static int count;
	
	Scanner input = new Scanner(System.in);
	
	//method to compare if two books are the same 
	public int compareBookObjects(Book b1, Book b2)
	{
		// if book name matches
		if (b1.bookName.equalsIgnoreCase(b2.bookName))
		{
			System.out.println("A book with this name already exists.");
			return 0;
		}
		
		// if book serial matches
		if (b1.serialNumber == b2.serialNumber)
		{
			System.out.println("A book with this serial number already exists."); 
			return 0;
		}
		
		return 1;
	}
	
	// method to add a book to the array of books
	public void addBook(Book b)
	{
		for (int i = 0; i < count; i++)
		{
			if (this.compareBookObjects(b, this.theBooks[i]) == 0)
				return;
		}
		
		if (count < 50)
		{
			theBooks[count] = b;
			count++;
		}
		
		else 
		{
			System.out.println("Theres no space to add more books");
		}
	}
	
	//method to search the books by serial number
	public void searchBySerialNumber()
	{
		System.out.println("\nsearch by serial number \n");
		
		int serialNumber;
		System.out.println("Enter the serial number of your book: ");
		serialNumber = input.nextInt();
		
		int flag = 0;
		System.out.println("serial number\t\tname\t\tauthor\t\tgenre\t\twhere purchased");
		
		for (int i = 0; i < count; i++)
		{
			if (serialNumber == theBooks[i].serialNumber)
			{
				System.out.println(theBooks[i].serialNumber + "\t\t" + theBooks[i].bookName + "\t\t" + theBooks[i].authorName + "\t\t" + theBooks[i].genre + "\t\t" + theBooks[i].wherePurchased);
				flag++; 
				return;
			}
		}
		
		if (flag == 0)
		{
			System.out.println("No book assigned to serial number " + serialNumber);
		}
	}
	
	//method to search by the authors name
	public void searchByAuthorName()
	{
		System.out.println("Search by author's name");
		input.nextLine();
		
		System.out.println("Enter the author's name:");
		String authorName = input.nextLine();
		
		int flag = 0;
		System.out.println("serial number\t\tname\t\tauthor\t\tgenre\t\twhere purchased");
		for (int i = 0; i < count; i++)
		{
			if (authorName.equalsIgnoreCase(theBooks[i].authorName))
			{
				System.out.println(theBooks[i].serialNumber + "\t\t" + theBooks[i].bookName + "\t\t" + theBooks[i].authorName + "\t\t" + theBooks[i].genre + "\t\t" + theBooks[i].wherePurchased);
				flag++;
			}
		}
		
		if (flag == 0)
		{
			System.out.println("No books of " + authorName + "found.");
		}
	}
	
	//method to display all of the books in the array
	public void showAllBooks()
	{
		System.out.println("\nshowing all books\n");
		System.out.println("serial number\t\tname\t\tauthor\t\tgenre\t\twhere purchased");
		
		for (int i = 0; i < count; i++)
		{
			System.out.println(theBooks[i].serialNumber + "\t\t" + theBooks[i].bookName + "\t\t" + theBooks[i].authorName + "\t\t" + theBooks[i].genre + "\t\t" + theBooks[i].wherePurchased);
		}
	}
	
	//method to create the menu screen
	public void displayMenu()
	{
		System.out.println("Press 1 to add a new book");
		System.out.println("Press 0 to exit the application");
		System.out.println("Press 2 to search a book");
		System.out.println("Press 3 to show all books");
		System.out.println("Please enter your choice: ");
	}
	
}