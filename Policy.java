public class Policy
{
    private static int policyCount = 0;
    
    private String policyNumber;
    private String providerName;
    private PolicyHolder policyHolder;
    
    public Policy()
    {
        policyNumber = "";
        providerName = "";
        policyHolder = new PolicyHolder();
        policyCount++;
    }
    
    public Policy(String policyNumber, String providerName, PolicyHolder policyHolder)
    {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.policyHolder = new PolicyHolder(policyHolder);
        policyCount++;
    }
    
    public void setPolicyNumber(String policyNumber)
    {
        this.policyNumber = policyNumber;
    }
    
    public void setProviderName(String providerName)
    {
        this.providerName = providerName;
    }
    
    public void setPolicyHolder(PolicyHolder policyHolder)
    {
        this.policyHolder = new PolicyHolder(policyHolder);
    }
    
    public String getPolicyNumber()
    {
        return policyNumber;
    }
    
    public String getProviderName()
    {
        return providerName;
    }
    
    public PolicyHolder getPolicyHolder()
    {
        return new PolicyHolder(policyHolder);
    }
    
    public static int getPolicyCount()
    {
        return policyCount;
    }
    
    public double calculatePolicyPrice()
    {
        final double BASE_PRICE = 600.0;
        final double AGE_FEE = 75.0;
        final double SMOKER_FEE = 100.0;
        final double BMI_FEE_RATE = 20.0;
        final int AGE_THRESHOLD = 50;
        final double BMI_THRESHOLD = 35.0;
        
        double price = BASE_PRICE;
        double bmi = policyHolder.calculateBMI();
        
        if (policyHolder.getAge() > AGE_THRESHOLD)
        {
            price += AGE_FEE;
        }
    
        if (policyHolder.getSmokingStatus().equalsIgnoreCase("smoker"))
        {
            price += SMOKER_FEE;
        }
       
        if (bmi > BMI_THRESHOLD)
        {
            price += (bmi - BMI_THRESHOLD) * BMI_FEE_RATE;
        }
       
        return price;
    }
    
    public String toString()
    {
        return String.format("Policy Number: %s\n" +
                             "Provider Name: %s\n" +
                             "%s\n" +
                             "Policy Price: $%.2f",
                             policyNumber, providerName, 
                             policyHolder.toString(),
                             calculatePolicyPrice());
    }
}