import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;

/**
 * This will read the insurance policy from the textfile PolicyInformation.txt,
 * it stores Policy objects in an ArrayList and displays each policy's
 * details, and reports the number of smokers and non-smokers.
 */
public class Project_Josue_Samuell
{
    public static void main(String[] args) throws IOException
    {
        String policyNumber;
        String providerName;
        String firstName;
        String lastName;
        int age;
        String smokingStatus;
        double height;
        double weight;
        
        int smokerCount = 0;
        int nonSmokerCount = 0;
        
        // This will open the text file for reading
        File file = new File("PolicyInformation.txt");
        Scanner inputFile = new Scanner(file);
        
        // This will create an ArrayList to store the Policy objects
        ArrayList<Policy> policies = new ArrayList<Policy>();
        
        // This will read all the policy records from the file
        while (inputFile.hasNext())
        {
            policyNumber = inputFile.nextLine();
            
            while (policyNumber.isEmpty() && inputFile.hasNextLine())
            {
                policyNumber = inputFile.nextLine();
            }
            
            if (!policyNumber.isEmpty())
            {
                providerName = inputFile.nextLine();
                firstName = inputFile.nextLine();
                lastName = inputFile.nextLine();
                age = inputFile.nextInt();
                inputFile.nextLine();
                smokingStatus = inputFile.nextLine();
                height = inputFile.nextDouble();
                weight = inputFile.nextDouble();
                
                if (inputFile.hasNextLine())
                {
                    inputFile.nextLine();
                }
                
                PolicyHolder holder = new PolicyHolder(firstName, lastName, age,
                                                       smokingStatus, height, weight);
                Policy policy = new Policy(policyNumber, providerName, holder);
                policies.add(policy);
            }
        }
        
        inputFile.close();
        
        
        for (int index = 0; index < policies.size(); index++)
        {
            Policy currentPolicy = policies.get(index);
            
            System.out.println(currentPolicy);
            System.out.println();
            
            if (currentPolicy.getPolicyHolder().getSmokingStatus().equalsIgnoreCase("smoker"))
            {
                smokerCount++;
            }
            else
            {
                nonSmokerCount++;
            }
        }
        
        
        System.out.println("There were " + Policy.getPolicyCount() + " Policy objects created.");
        System.out.println("The number of policies with a smoker is: " + smokerCount);
        System.out.println("The number of policies with a non-smoker is: " + nonSmokerCount);
        
    }
}