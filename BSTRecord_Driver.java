package CS215Project;
import java.util.Scanner;
import java.io.File;

public class BSTRecord_Driver {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		BSTRecords myBST = new BSTRecords();
		Scanner rowScanner = new Scanner(new File("ai_job_impact_Edited_.csv"));
		Scanner colScanner;
		Scanner inputScanner = new Scanner(System.in);
		
		rowScanner.nextLine(); //Skip header row
		
		while(rowScanner.hasNextLine()) {
			String rowString = rowScanner.nextLine();
			colScanner = new Scanner(rowString);
			colScanner.useDelimiter(",");
			
			double prodChange = Double.parseDouble(colScanner.next());
			String adoptionLevel = colScanner.next();
			int autoRisk = Integer.parseInt(colScanner.next());
			String jobRole = colScanner.next();
			String industry = colScanner.next();
		
		
			AIJobRecord newRec = new AIJobRecord(prodChange, adoptionLevel, autoRisk, jobRole, industry);
		
			myBST.putItem(newRec);
			colScanner.close();
		}
		
		rowScanner.close();
		
		System.out.println("Input AI Automation Risk Level (1 = Low, 2 = Medium, 3 = High): ");
		int riskLevel = -1;
		
		if (riskLevel != 1 && riskLevel != 2 && riskLevel != 3) {
			while (riskLevel != 1 && riskLevel != 2 && riskLevel != 3) {
				try {
					riskLevel = inputScanner.nextInt();

					if (riskLevel != 1 && riskLevel != 2 && riskLevel != 3) {
						System.out.println("Invalid risk level. Please enter 1, 2, or 3.");
					}
				}
				catch (Exception e) {  // catches InputMismatchException
					System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
					inputScanner.next(); // clear the invalid input
				}
			}

			System.out.println("\nRecords with AI Automation Risk Level " + riskLevel + ":\n");
			myBST.printRecords(riskLevel);

			inputScanner.close();
	}

}
	}
	
