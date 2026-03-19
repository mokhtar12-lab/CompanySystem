public class HourlyEmployee extends Employee{
    protected double HOUR_RATE;
    protected int NUMBER_OF_HOURS;

    // constructor
    public HourlyEmployee(){} 
    public HourlyEmployee(String name, String address, int ssn, double hour_rate, int number_of_hours ) {
        super(name, address, ssn);
        HOUR_RATE = hour_rate;
        NUMBER_OF_HOURS = number_of_hours;
    } 
    // -----------------------------------------------

    // Setters 
    public void SetHourRate ( double hour_rate ){
        HOUR_RATE = hour_rate;
    }
    public void SetNumberOfHours ( int number_of_hours ) {
        NUMBER_OF_HOURS = number_of_hours;
    }

    // Abstract Method is used to calculate the earning of the employee
    @Override
    public double Earning() {
        return HOUR_RATE * NUMBER_OF_HOURS;
    }


    // Interface Methods
    @Override
    public void DisplayAllDetails(){
        System.out.println( "Hourly Employee :" );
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