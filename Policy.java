/**
 * This Policy class will model an insurance policy and calculate
 * the policyholder's BMI and the price of their policy
 */
public class Policy
{
    private String policyNumber;
    private String providerName;
    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;
    private double height;
    private double weight;

    /**
     * No-arg constructor this constructor sets these fields to their default values.
     */
    public Policy()
    {
        policyNumber = "";
        providerName = "";
        firstName = "";
        lastName = "";
        age = 0;
        smokingStatus = "";
        height = 0.0;
        weight = 0.0;
    }

    /**
     * This constructor will accept arguments for all policy fields.
     * @param policyNumber This is the policy number.
     * @param providerName This is the insurance provider name.
     * @param firstName This is the policyholder's first name.
     * @param lastName This is the policyholder's last name.
     * @param age This is for the policyholder's age.
     * @param smokingStatus This is for the smoking status of the policyholder ("smoker or "non-smoker").
     * @param height This is the policyholder's height in inches.
     * @param weight This is for the policyholder's weight in pounds.
     */
    public Policy(String policyNumber, String providerName, String firstName,
                  String lastName, int age, String smokingStatus,
                  double height, double weight)
    {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }

    /**
     * This will set the policy number.
     * @param policyNumber This is for the policy number.
     */
    public void setPolicyNumber(String policyNumber)
    {
        this.policyNumber = policyNumber;
    }

    /**
     * This will set the insurance provider name.
     * @param providerName This is the insurance provider name.
     */
    public void setProviderName(String providerName)
    {
        this.providerName = providerName;
    }

    /**
     * This wil set the policyholder's first name.
     * @param firstName The policyholder's first name.
     */
    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    /**
     * This will set the policyholder's last name.
     * @param lastName The policyholder's last name.
     */
    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }
    
    /**
     * This will set the age of the policyholder.
     * @param age This is the policyholder's age.
     */
    public void setAge(int age)
    {
        this.age = age;
    }
    
    /**
     * This will set the policyholder's smoking status
     * @param smokingStatus This is the smoking status of the policyholder 
     */
    public void setSmokingStatus(String smokingStatus)
    {
        this.smokingStatus = smokingStatus;
    }

    /**
     * This will set the height of the policyholder.
     * @param height This is the policyholder's height.
     */
    public void setHeight(double height)
    {
        this.height = height;
    }
    
    /**
     * This will set the weight of the policyholder.
     * @param weight This is the weight of the policyholder.
     */
    public void setWeight(double weight)
    {
        this.weight = weight;
    }

    /**
     * This will return the policy number.
     * @return the policy number.
     */
    public String getPolicyNumber()
    {
        return policyNumber;
    }

    /**
     * This returns the insurance provider name.
     * @return provider name.
     */
    public String getProviderName()
    {
        return providerName;
    }

    /**
     * This will return the first name of the policyholder.
     * @return the first name of the policyholder.
     */
    public String getFirstName()
    {
        return firstName;
    }

    /**
     * This will return the last name of the policyholder.
     * @return the last name of the policyholder.
     */
    public String getLastName()
    {
        return lastName;
    }

    /**
     * This will return the age of the policyholder.
     * @return the age of the policyholder.
     */
    public int getAge()
    {
        return age;
    }

    /**
     * This will return the smoking status of the policyholder.
     * @return the smoking status of the policyholder.
     */
    public String getSmokingStatus()
    {
        return smokingStatus;
    }

    /**
     * This will return the height of the policyholder.
     * @return the height of the policyholder.
     */
    public double getHeight()
    {
        return height;
    }

    /**
     * This will return the weight of the policyholder.
     * @return the weight of the policyholder.
     */
    public double getWeight()
    {
        return weight;
    }

    /**
     * This will calculate and return the BMI of the policyholder.
     * @return calculated BMI
     */
    public double calculateBMI()
    {
        final double BMI_FACTOR = 703.0;
        return (weight * BMI_FACTOR) / (height * height);
    }

    /**
     * This will calculate and return the total price of the insurance policy.
     * @return the calculated price of the policy.
     */
    public double calculatePolicyPrice()
    {
        final double BASE_PRICE = 600.0;
        final double AGE_FEE = 75.0;
        final double SMOKER_FEE = 100.0;
        final double BMI_FEE_RATE = 20.0;
        final int AGE_THRESHOLD = 50;
        final double BMI_THRESHOLD = 35.0;

        double price = BASE_PRICE;
        double bmi = calculateBMI();

        if (age > AGE_THRESHOLD)
        {
            price += AGE_FEE;
        }

        if (smokingStatus.equalsIgnoreCase("smoker"))
        {
            price += SMOKER_FEE;
        }

        if (bmi > BMI_THRESHOLD)
        {
            price += (bmi - BMI_THRESHOLD) * BMI_FEE_RATE;
        }

        return price;
    }
}