public class PolicyHolder
{
    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;
    private double height;
    private double weight;
    
    
    public PolicyHolder()
    {
        firstName = "";
        lastName = "";
        age = 0;
        smokingStatus = "";
        height = 0.0;
        weight = 0.0;
    }
    
    
    public PolicyHolder(String firstName, String lastName, int age,
                        String smokingStatus, double height, double weight)
    {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }
    
    
    public PolicyHolder(PolicyHolder object2)
    {
        firstName = object2.firstName;
        lastName = object2.lastName;
        age = object2.age;
        smokingStatus = object2.smokingStatus;
        height = object2.height;
        weight = object2.weight;
    }
    
    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }
    
    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }
    
    public void setAge(int age)
    {
        this.age = age;
    }
    
    public void setSmokingStatus(String smokingStatus)
    {
        this.smokingStatus = smokingStatus;
    }
    
    public void setHeight(double height)
    {
        this.height = height;
    }
    
    public void setWeight(double weight)
    {
        this.weight = weight;
    }

    public String getFirstName()
    {
        return firstName;
    }
    
    public String getLastName()
    {
        return lastName;
    }
    
    public int getAge()
    {
        return age;
    }
    
    public String getSmokingStatus()
    {
        return smokingStatus;
    }
    
    public double getHeight()
    {
        return height;
    }
    
    public double getWeight()
    {
        return weight;
    }
    
    public double calculateBMI()
    {
        final double BMI_FACTOR = 703.0;
        return (weight * BMI_FACTOR) / (height * height);
    }
    
    public String toString()
    {
        return String.format("Policyholder's First Name: %s\n" +
                             "Policyholder's Last Name: %s\n" +
                             "Policyholder's Age: %d\n" +
                             "Policyholder's Smoking Status (Y/N): %s\n" +
                             "Policyholder's Height: %.1f inches\n" +
                             "Policyholder's Weight: %.1f pounds\n" +
                             "Policyholder's BMI: %.2f",
                             firstName, lastName, age, smokingStatus,
                             height, weight, calculateBMI());
    }
}