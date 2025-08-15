package library;
import java.util.Scanner;

public class Book 
{
	public int serialNumber;
	public String bookName;
	public String authorName;
	public String genre;
	public String wherePurchased;
	public Rating rating;
	
	Scanner input = new Scanner(System.in);
	
	// method to create a new book in the system
	public Book()
	{
		System.out.println("Enter the serial no of the book: ");
		this.serialNumber = input.nextInt();
		input.nextLine();
		
		System.out.println("Enter book name: ");
		this.bookName = input.nextLine();
		
		System.out.println("Enter the name of the author: ");
		this.authorName = input.nextLine();
		
		System.out.println("Enter the genre of the book: ");
		this.genre = input.nextLine();
		
		System.out.println("Enter where the book was purchased: ");
		this.wherePurchased = input.nextLine();
		
		System.out.println("Enter your rating for the book: ");
		this.rating = new Rating();
	}
}
