public class SalariedEmployee extends Employee{
    protected double SALARY;
    protected double BONUS;
    protected double DEDUCTION;

    // Constructor
    public SalariedEmployee() {}
    public SalariedEmployee( String name, String address, int ssn, double salary, double bonus, double deduction ) {
        super(name, address, ssn);
        SALARY = salary;
        BONUS = bonus;
        DEDUCTION = deduction;
    }

    // Setters
    public void SetSalary ( double salary ) {
        SALARY = salary;
    }
    public void SetBonus( double bonus ) {
        BONUS = bonus;
    }
    public void SetDeduction( double deduction ) {
        DEDUCTION = deduction;
    }

    // Abstract Methods
    @Override
    public double Earning() {
        return SALARY + BONUS - DEDUCTION ;
    }

    // Interface Methods
    @Override
    public void DisplayAllDetails(){
        System.out.println( "Salary Employee :" );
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