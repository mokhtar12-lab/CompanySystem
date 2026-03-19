public class CommissionEmployee extends Employee{
    protected double GROSS_SALES;
    protected double COMMISSION_RATE;

    // constructor
    public CommissionEmployee(){} 
    public CommissionEmployee( String name, String address, int ssn, double gross_sales, double rate ) {
        super(name, address, ssn);
        GROSS_SALES = gross_sales;
        COMMISSION_RATE = rate;
    } 
    // -----------------------------------------------

    // Setters 
    public void SetGross_Sales ( double gross_sales ){
        GROSS_SALES = gross_sales;
    }
    public void SetCommission_Rate ( double commissionRate ) {
        COMMISSION_RATE = commissionRate;
    }
    // -----------------------------------------------


    // Abstract Method is used to calculate the earning of the employee
    @Override
    public double Earning() {
        return GROSS_SALES * COMMISSION_RATE;
    }

    // Interface Methods
    @Override
    public void DisplayAllDetails(){
        System.out.println( "Commission Employee :" );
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
