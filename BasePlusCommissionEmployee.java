public class BasePlusCommissionEmployee extends CommissionEmployee{
    protected double BASE;

    // Constructor
    public BasePlusCommissionEmployee() {}
    public BasePlusCommissionEmployee(String name, String address, int ssn, double grossSales, double commissionRate, double base ) {
        super(name, address, ssn, grossSales, commissionRate);
        BASE = base;
    }

    // Setters
    public void SetBase ( double base ) {
        BASE = base;
    }

    // Abstract Methods
    @Override
    public double Earning(){
        return BASE + GROSS_SALES * COMMISSION_RATE;
    }

        // Interface Methods
    @Override
    public void DisplayAllDetails(){
        System.out.println( "Base Plus Commission Employee :" );
        System.out.println( "--------------------" );
        System.out.println( "Name is : " + NAME );
        System.out.println( "Address is :" + ADDRESS );
        System.out.println( "Gender is : " + SEX );
        System.out.println( "ssn is : " + SSN );
        System.out.println( "Name of Company is : " + COMPANY_NAME );
        System.out.println( "Fax is : " + FAX );
        System.out.println( "----------------------------" );
    }

    @Override
    public void DisplayEarning() {
        System.out.println( "Earning is : " + Earning() );
        System.out.println( "=================================================" );
    }
}