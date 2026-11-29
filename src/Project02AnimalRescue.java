import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/*
 * Name: Amani Murillo
 * Class: CS1050
 * Description: Animal Rescue Center Analysis - Iteration 02
 */

// java doc comments start with an @


public class Project02AnimalRescue
{
	public static void main(String[] args)
	{
		
		displayProgramSummary();

		// ===== TEST 1 =====
		String fileName = "rescue1.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Happy Tails Rescue", 5);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\nEnding Analysis for: " + rescue.getRescueName());
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		
		
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		displayProgramSummary();

		// ===== TEST 2 =====
		fileName = "rescue2.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Second Chance Rescue", 3);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		System.out.println("\nEnd of program");
	}

	
	// ================= SETUP =================
	public static void rescueSetUp(String fileName, RescueCenter rescue) throws FileNotFoundException
	{
		File inputFile = new File(fileName);
		Scanner fileScanner = new Scanner(inputFile);

		while (fileScanner.hasNext())
		{
			// Add code to read the values from the file
			// Implement using lecture and Dealership Example
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyFoodAmount = fileScanner.nextDouble();

			Animal animal = new Animal(name, species, weight, dailyFoodAmount);
			rescue.addAnimal(animal);
		}

		fileScanner.close();
	}

	// ================= ANALYSIS =================
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException
	{
		rescue.displayAnimalResults();

		System.out.println("\n========== " + rescue.getRescueName() + " Food Analysis ==========");
		System.out.println("Total number of animals: " + rescue.getAnimalCount());
		System.out.printf("Total weekly food required: %.2f cups%n", rescue.calculateTotalWeeklyFood());

		double average = rescue.calculateAverageDailyFood();
		System.out.printf("Average daily food amount: %.2f cups%n", average);
		rescue.displayAnimalsAtOrAboveAverageDailyFood(average);
		System.out.println("========================================");

		String outputFileName = rescue.getRescueName().replace(" ", "") + ".txt";
		rescue.writeAnimalsToFile(outputFileName);
	}
	

	// ================= DISPLAY =================
	public static void displayProgramSummary()
	{
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Displays each animal's weight Category and weekly food");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("Writes rescue information and analysis to a file");
	}
}

//================= ANIMAL CLASS =================
//After independently implementing and testing the Animal class,
//add your completed Animal class below.

// Storing name,species,weight and daily food amount

class Animal
{
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;


	// actual animal object
	// needs to be inside class
	
	public Animal(String name,String species,double weight,double DailyFoodAmount) 
	{
		// this. saves the values passed into the animal object
		
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = DailyFoodAmount;
		
	}
	
	/* gives access to name
	 * 
	 * @return name
	 */
	
	public String getName()
	{
		return name;
	}
	
	/* gives access to species
	 * 
	 * @return species
	 */
	
	public String getSpecies()
	{
		return species;
	} 
	
	/* gives access to weight
	 * 
	 * @return weight
	 */
	
	public double getWeight()
	{
		return weight;
	} 
	
	/* gives access to dailyFoodAmount
	 * 
	 * @return dailyFoodAmout
	 */
	
	public double getDailyFoodAmount()
	{
		return dailyFoodAmount;
	}
	
	/* calculates weekly amount of food per animal
	 * 
	 * @ return weeklyFood
	 */
	
	public double calculateWeeklyFood()
	{
		double weeklyFood = dailyFoodAmount * 7;
		
		return weeklyFood;
	}
	
	/* categorizes animals based on weight
	 * 
	 * @return category
	 */
	
	public String determineWeightCategory()
	{
		String category;
		
		if (weight >= 100)
		{
			category = "Extra Large";
		}
		
		else if (weight >= 50) 
		{
			category = "Large";
		}
		
		else if (weight >= 20)
		{
			category = "Medium";
		}
		
		else 
		{
			category = "Small";
		}
		
		return category;
	}// end of method
	
	
	public void displayAnimalAnalysis() 
	{
		System.out.println("Name: " + name);
		System.out.println("Species: " + species);
		System.out.printf("Weight: %.1f lbs%n", weight );
		System.out.println("Weight Category: " + determineWeightCategory());
		System.out.printf("Daily food amount: %.2f cups%n", dailyFoodAmount);
		System.out.printf("Weekly food amount: %.2f cups%n", calculateWeeklyFood());

	}// end of method
	
} //end of animal class

//================= RESCUE CENTER CLASS =================
//After independently implementing and testing each RescueCenter
//method, add your completed RescueCenter class below.

/* Stores animals
 * 
 */

class RescueCenter 
{
	private String rescueName;
	private Animal [] animals;
	private int animalCount;
	
	public RescueCenter(String rescueName, int maxAnimals)
	{
		this.rescueName = rescueName;
		
		// maxAnimals will be the array size
		animals = new Animal[maxAnimals];
		
		animalCount = 0;
		
	} // end of method
	
	
	/* gives access to rescueName
	 * 
	 * @return rescueName
	 */
	
	public String getRescueName() 
	{
		return rescueName;
	}
	
	
	/* gives access to animalCount
	 * 
	 * @return animalCount
	 */
	
	public int getAnimalCount() 
	{
		return animalCount;
	}
	
	// adds an animal to rescue if their is room
	
	public void addAnimal(Animal animal) 
	{
		// will not add if rescue is full
		if(animalCount < animals.length)
		{
			animals[animalCount] = animal;
			
			animalCount++;
		}
		
		else
		{
			System.out.println(rescueName + " is full. Can't add " + animal.getName());
		}
	}// end of method
		
		
	// displays rescue information and all animals
		 
	public void displayAnimalResults() 
	{
			System.out.println("");
			System.out.println("========== Animal " + rescueName + " Summary ==========");
			
			System.out.println("Rescue Name: " + rescueName);
			System.out.println("Maximum number of animals: " + animals.length);
			System.out.println("Current number of animals: " + animalCount);
			System.out.println("");
		
		
			for(int i = 0; i < animalCount; i++) 
			{
				animals[i].displayAnimalAnalysis();
			
				System.out.println("------------------------");
			}
		
	}
	
	/* calculates the combined weekly total of all animals
	 * 	
	 * @return totalWeeklyFood
	 */
	
	public double calculateTotalWeeklyFood() 
	{
		double totalWeeklyFood = 0;
		
		for (int i = 0; i < animalCount; i++) 
		{
			totalWeeklyFood = totalWeeklyFood + animals[i].calculateWeeklyFood();
		}
		
		return totalWeeklyFood;
		
		
	}// end of method
	
	
	/* calculates the average amount of daily food
	 * 
	 * @return average
	 */
	
	public double calculateAverageDailyFood()
	{
		double totalDailyFood = 0;
		
		for (int i = 0; i < animalCount; i++) 
		{
			totalDailyFood = totalDailyFood + animals[i].getDailyFoodAmount();
		}
		
		double average = totalDailyFood / animalCount;
		
		return average;
		
	}// end of method
	
	
	//displays animals have a daily food at or above the average
	
	public void displayAnimalsAtOrAboveAverageDailyFood(double average) 
	{
		System.out.println("Animals at or above the average daily food amount: ");
		
		for (int i = 0; i < animalCount; i++) 
		{
			if (animals[i].getDailyFoodAmount() >= average) 
			{
				System.out.printf("%s: %.2f cups%n", animals[i].getName(), animals[i].getDailyFoodAmount());
			}
			
		}
	}// end of method
	
	
	// writes to a file
	
	public void writeAnimalsToFile(String fileName) throws FileNotFoundException 
	{
		
		File outputFile = new File (fileName);
		PrintWriter fileWriter = new PrintWriter(outputFile);
		
		fileWriter.println("========== Animal " + rescueName + " Summary ==========");
		fileWriter.println("");
		
		fileWriter.println("Rescue Name: " + rescueName);
		fileWriter.println("Maximum number of animals: " + animals.length);
		fileWriter.println("Current number of animals: " + animalCount);
		System.out.println("Results written to file: " + outputFile.getAbsolutePath());
		
		
		// writes information for stored animals
		
		for(int i = 0; i < animalCount; i++) 
		{
			fileWriter.println("");
			fileWriter.println("Name: " + animals[i].getName());
			fileWriter.println("Species: " + animals[i].getSpecies());
			fileWriter.printf("Weight: %.1f lbs%n", animals[i].getWeight());
			fileWriter.println(" Weight Category: " + animals[i].determineWeightCategory());
			fileWriter.printf("Daily food amount: %.2f cups%n", animals [i].getDailyFoodAmount());
			fileWriter.printf("Weekly food amount: %.2f cups%n", animals[i].calculateWeeklyFood());
			fileWriter.println("----------------------------------------");
		}
		
		
		fileWriter.println("");
		fileWriter.println("========== " + rescueName + " Food Analysis ==========");
		fileWriter.println("Total number of animals: " + animalCount);
		fileWriter.printf("Total weekly food required: %.2f cups%n", calculateTotalWeeklyFood());
		
		double average = calculateAverageDailyFood();
		
		fileWriter.printf("Average daily food amount: %.2f cups%n", average);
		fileWriter.println("Animals at or above the average daily food amount:");
		
		for (int i = 0; i < animalCount; i++) 
		{
			if (animals[i].getDailyFoodAmount() >= average)
			{
				fileWriter.printf("%s: %.2f cups%n", animals[i].getName(), animals[i].getDailyFoodAmount());
			}
		}
		
		fileWriter.println("========================================");
		
		fileWriter.close();
		
		
	}// end of method

	
	
}// end of Rescue class
