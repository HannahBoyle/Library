package library;
import java.util.Scanner;

public class Rating 
{
	public int starRating;
	public String typeOfMedia;
	public int yearRead;
	
	Scanner input = new Scanner(System.in);
	
	//method to create a new rating 
	public Rating()
	{
		System.out.println("Enter the star rating of the book: ");
		this.starRating = input.nextInt();
		input.nextLine();
		
		System.out.println("Enter the type of media of the book: ");
		this.typeOfMedia = input.nextLine();
		
		System.out.println("Enter the year you read this book: ");
		this.yearRead = input.nextInt();
		input.nextLine();
	}
}
