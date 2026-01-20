import java.util.Scanner;


/*
 * Project Name: Dog Daycare Application
 * Author: Nicholas Martinez
 * Date: 1/20/2026
 *
 * Purpose:
 * This program simulates an intake application for a dog daycare.
 * It determines whether a dog is eligible to join the daycare based
 * on user-provided information.
 *
 * What the program does:
 * - Welcomes the user to the dog daycare
 * - Asks if they want to apply for daycare
 * - Collects owner and dog information
 * - Verifies vaccination status
 * - Checks for aggression history
 * - Determines whether the dog is approved, denied, or placed separately
 *
 * Key decisions answered by the program:
 * - Is the dog vaccinated?
 * - Does the dog have a history of aggression?
 * - Should the dog join group play or be separated?
 *
 * Concepts used:
 * - User input with Scanner
 * - if / else decision statements
 * - Boolean logic
 * - Early program termination using return
 */


public class dogApplication {
	public static void main(String[] args)
	{
		// Input User Scanner
		Scanner input = new Scanner(System.in);



		System.out.println("Welcome to our dog daycare!");
		System.out.println("Would like to see if your dog can be a part of our daycare pack? (yes/no)");



		// If else statement with Loop
		String answer1 = input.nextLine();



		if (answer1.equalsIgnoreCase("yes")) {
			System.out.println("Great! What is your First name?");
		}

		else if (answer1.equalsIgnoreCase("no")) {
			System.out.println("Okay, no problem! You have a wonderful day!");
			input.close();
			return;
		}
		else {
			System.out.println("Please Answer with \"yes\" or \"no\".");
			input.close();
			return;
		}






		/*
		________________________________________________________________________________________
		Ask for Basic Information such as name, dog name, size, age, and history of aggression,
		and then a small note of what to know about the dog like if the dog is good with people,
		is he/she trained, does the dog have anxiety and so on.
		 ________________________________________________________________________________________
		*/


		String  clientFirstName      = input.nextLine();

		System.out.println("Enter your last name.");
		String  clientLastName       = input.nextLine();

		System.out.println("Hello, "+ clientFirstName + " " + clientLastName + " What is your dog's name?");
		String  dogName              = input.nextLine();


		System.out.println("Enter "+ dogName + "'s breed?");
		String  dogBreed             = input.nextLine();

		System.out.println("Enter "+ dogName + "'s gender?");
		String  dogSex             = input.nextLine();

		System.out.println("Enter "+ dogName + "s age?");
		int     age                 =  input.nextInt();

        input.nextLine();
        
		System.out.println("Enter "+ dogName + "s weight?");
		double  weight                 =  input.nextDouble();

		input.nextLine();

		System.out.println("Is "+ dogName +" vaccinated? (yes/no)");
		String vaccinated            =  input.nextLine();

		boolean vax;
		if (vaccinated.equalsIgnoreCase("yes")) {
			vax = true;
		} else {
			vax = false;
		}

		if (vax) {
			System.out.println("Vaccination is confirmed.");
		} else {
			System.out.println("Vaccination is required. Please return with records.");
			input.close();
			return;
		}
		System.out.println("What is " + dogName + "s Size? Small, Medium or Large?");

		String dogsize = input.nextLine();

		System.out.println("Has " + dogName + " had any aggression history towards other dogs? (yes/no)");

		String dogAggression            =  input.nextLine();

		boolean aggresive;
		if (dogAggression.equalsIgnoreCase("yes")) {
			aggresive = true;
		} else {
			aggresive = false;
		}

		if (aggresive) {
			System.out.println(dogName + " will be a separate from group play.");
		} else {
			System.out.println(dogName + " will be placed in group.");
		}
		
		
	
		System.out.println("Is there any note you want to share about " + dogName + "?");
		String note = input.nextLine();

		// Display all Information

		System.out.println("Application\n");
		System.out.println("Owner: "+ clientLastName + ", " + clientFirstName + "\n");
		System.out.println("Dog Information \n");
		System.out.println("Dog Name: " + dogName + "\t Age: " + age + "\tsex: " + dogSex + "\t Size/Weight: " +dogsize + "/" + weight + " lbs");
		
		String vaxText = vax ? "yes" : "no";
		String sepText = aggresive ? "yes" : "no";
		
		System.out.println("Breed: " + dogBreed + "\t Vax Shot:" + vaxText + "\t seperate: "  + sepText);
		System.out.println("Note: " + note);
		
		input.close();

	}
}
