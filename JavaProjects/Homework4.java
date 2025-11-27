//Gracie Bergmann
import java.util.Scanner;
public class Homework4 {

	public static final String KM ="1";
	public static final String IN = "2";
	public static final String FT = "3";
	public static final String QUIT = "4";
	
	public static void main(String[] args) {
			Homework4 m = new Homework4();
			m.start();
		}
		public void start()
		{
				Scanner key = new Scanner(System.in);
				System.out.println("Welcome to measure converter!");
				boolean quit = false;
				while(!quit)
				{
					System.out.println("Select what you would like to convert your meters to (enter 1-4) \n1. Convert to Kilometers \n2. Convert to inches "
							+ "\n3.Convert to feet \n4. Quit the Program"); //user chooses what they want to convert meters to
					String unit2 = key.nextLine();
					if (!(unit2.equals(KM) || unit2.equals(IN) || unit2.equals(FT) || unit2.equals(QUIT))) //validates input. program only accepts 1-4. other measurements are invalid
					{
						System.out.println("Invalid unit, Try again.");
						continue;
					}
					else if(unit2.equals(QUIT))
					{
						System.out.println("Exiting the program!");
						quit = true;
						break;
					} 
					System.out.println("Enter the number of meters you would like to convert to "+unit2+ ": "); //allows user to insert number of meters
					double meters = key.nextDouble();
					key.nextLine();
					if(meters <0)
					{
						System.out.println("Invalid length. Exiting the program!"); //no negative measurements
						System.exit(0);
					}
					double result = 0.0;
					if(unit2.equalsIgnoreCase(KM))//runs showKilometers method
						{
							showKilometers(meters); 
						}
					else if(unit2.equalsIgnoreCase(IN))//runs showInches method
						{
							showInches(meters);
						}	
					else if(unit2.equalsIgnoreCase(FT))//runs showFeet method
						{
							showFeet(meters);
						}
					
					else
					{
						result = meters;
					}
				}
		}
			public void showKilometers(double meters)//method converts to kilometer and prints out answer
			{
				double kilometers=  meters /1000;
				System.out.println("There are "+kilometers+" kilometers in " +meters+ " meters.");
			} 
			public void showInches(double meters) //method converts to inches and prints out answer
			{
				double inches=  meters * 39.37;
				System.out.println("There are "+inches+" inches in " +meters+ " meters.");
				
			}
			public void showFeet(double meters) //method converts to feet and prints out answer
			{
				double feet = meters * 3.281;
				System.out.println("There are "+feet+" feet in " +meters+ " meters.");
			}
	}


