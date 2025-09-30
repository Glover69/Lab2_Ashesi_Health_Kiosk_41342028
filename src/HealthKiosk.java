//import java.util.Random;
import java.util.Scanner;

public class HealthKiosk {
    public static void main(String[] args) {

        // Initializing scanner, random and defining variables
        Scanner userInput = new Scanner(System.in);
//        Random random = new Random();

        char serviceCodeInput;
        String deskType = "";

        double weight;
        double height;
        double BMI;
        double finalBMI = 0;
        int healthMetricInput = 0;
        double requiredDosage;
        int numberOfTablets;
        double angleInDegrees;
        double angleInRadians;
        int randomNumber;


        System.out.println("---------- Welcome to Ashesi Health Kiosk ----------");

        // Task 1 & 2
        // Prompting user to enter service code
        System.out.println("Enter service code (P/L/T/C): ");
        serviceCodeInput = userInput.nextLine().toUpperCase().charAt(0);

        // Switch case to direct user to desired desk based on input
        switch(serviceCodeInput){
            case 'P':
                System.out.println("Go to: Pharmacy Desk");
                deskType = "Pharmacy";
                break;
            case 'L':
                System.out.println("Go to: Lab Desk");
                deskType = "Lab";
                break;
            case 'T':
                System.out.println("Go to: Triage Desk");
                deskType = "Triage";
                break;
            case 'C':
                System.out.println("Go to: Counseling Desk");
                deskType = "Counseling";
                break;
            default:
                System.out.println("Invalid Service Code");
                break;
        }

        // The block for when the user goes to the Triage desk
        if (deskType.equals("Triage")){

            System.out.println("Choose a health metric: \n 1. BMI \n 2. Dosage round-up \n 3. Simple trig helper");
            healthMetricInput = userInput.nextInt();


            switch (healthMetricInput){
                case 1:
                    System.out.println("----- BMI Calculation -----\n");
                    System.out.println("Enter your weight (in kg): ");
                    weight = userInput.nextDouble();

                    System.out.println("Now, enter your height (in m): ");
                    height = userInput.nextDouble();

                    BMI = weight / Math.pow(height, 2);
                    finalBMI = Math.round(BMI * 10) / 10.0;

                    if (finalBMI < 18.5){
                        System.out.println("BMI: " + finalBMI + " Category: Underweight");
                    }else if (finalBMI >= 18.5 && finalBMI <= 24.9){
                        System.out.println("BMI: " + finalBMI + " Category: Normal");
                    }else if (finalBMI >= 25.0 && finalBMI <= 29.9){
                        System.out.println("BMI: " + finalBMI + " Category: Overweight");
                    }else if (finalBMI >= 30){
                        System.out.println("BMI: " + finalBMI + " Category: Obese");
                    }
                    break;

                case 2:
                    System.out.println("----- Dosage round up -----\n");

                    System.out.println("Enter the required dosage (mg): ");
                    requiredDosage = userInput.nextDouble();

                    numberOfTablets = (int) Math.ceil(requiredDosage / 250);

                    System.out.println(numberOfTablets + " tablets are required for a dosage of " + requiredDosage + " mg");
                    break;

                case 3:
                    System.out.println("----- Simple trig helper -----\n");

                    System.out.println("Enter an angle in degrees: ");
                    angleInDegrees = userInput.nextDouble();

                    angleInRadians = Math.toRadians(angleInDegrees);

                    double angleSinValue = Math.sin(angleInRadians);
                    double angleCosValue = Math.cos(angleInRadians);

                    angleSinValue = Math.round(angleSinValue * 1000) / 1000.0;
                    angleCosValue = Math.round(angleCosValue * 1000) / 1000.0;

                    System.out.println("sin(" + angleInRadians + ") = " + angleSinValue);
                    System.out.println("cos(" + angleInRadians + ") = " + angleCosValue);
            }
        }







        // Task 3

        // Generating random characters using the ASCII range (65-90)
        randomNumber = 65 + (int)(Math.random() * 26);

        char letter = (char) randomNumber;

        // use the random utility to randomize between the start and end values
//        int num1 = random.nextInt(3, 10);
//        int num2 = random.nextInt(3, 10);
//        int num3 = random.nextInt(3, 10);
//        int num4 = random.nextInt(3, 10);

        int num1 = 2 + (int)(Math.random() * 10);
        int num2 = 2 + (int)(Math.random() * 10);
        int num3 = 2 + (int)(Math.random() * 10);
        int num4 = 2 + (int)(Math.random() * 10);


        String finalID = String.valueOf(letter) + String.valueOf(num1) + String.valueOf(num2) + String.valueOf(num3) + String.valueOf(num4);

        if(finalID.length() == 5 && Character.isLetter(finalID.charAt(0)) && Character.isDigit(finalID.charAt(1)) && Character.isDigit(finalID.charAt(2)) && Character.isDigit(finalID.charAt(3)) && Character.isDigit(finalID.charAt(4))){
            System.out.println("ID OK. \nYour patient ID is: " + finalID);
        }else{
            System.out.println("Invalid ID. First character must be a letter followed by 4 numbers.");
        }







        // Task 4
        String firstName;
        char firstLetterOfName;
        char finalLetter;
        String lastCharsOfFinalID;
        int roundedBMI = 0;
        String finalCodeDisplay = "";

        // Prompting the user to enter their first name
        System.out.println("Enter your first name: ");
        firstName = userInput.next();

        firstLetterOfName = firstName.toUpperCase().charAt(0);

        // Cast to an integer to get its equivalence and move up 2x
        finalLetter = (char)('A' + (firstLetterOfName - 'A' + 2) % 26);

        System.out.println("Base letter: " + firstLetterOfName);
        System.out.println("Shifted letter of base letter: " + finalLetter);

        lastCharsOfFinalID = String.valueOf(finalID.charAt(3)) + String.valueOf(finalID.charAt(4));

        System.out.println("Last two characters of your ID: " + lastCharsOfFinalID);


        if(deskType.equals("Triage") && healthMetricInput == 1){
            roundedBMI = (int) Math.round(finalBMI);
            System.out.println("BMI = " + finalBMI + " rounded to " + roundedBMI);
        }

        if (roundedBMI != 0){
            finalCodeDisplay = String.valueOf(finalLetter) + String.valueOf(lastCharsOfFinalID) + "-" + String.valueOf(roundedBMI);
        }else{
            finalCodeDisplay = String.valueOf(finalLetter) + String.valueOf(lastCharsOfFinalID) + "-00";
        }

        System.out.println("Display code: " + finalCodeDisplay);







        // Task 5 (Summary)
        System.out.println("Summary: " + deskType.toUpperCase() + " | " + "ID = " + finalID + " | " + "Code = " + finalCodeDisplay);

    }
}
