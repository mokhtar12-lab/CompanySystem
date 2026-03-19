public class MainCompany {
    public static void main( String[] args ) {

        // Salary Employee
        SalariedEmployee salary = new SalariedEmployee( "Ahmed", "Giza", 123, 5000.0, 500.0, 100 );
        salary.DisplayAllDetails();
        salary.DisplayEarning();

        // Hourly Employee
        HourlyEmployee hour = new HourlyEmployee( "mohamed", "Cairo", 123, 100.0, 50);
        hour.DisplayAllDetails();
        hour.DisplayEarning();

        // Commission Employee
        CommissionEmployee commission = new CommissionEmployee( "jon", "Alex", 123, 1000.0, 3 );
        commission.DisplayAllDetails();
        commission.DisplayEarning();


        // Base Plus Commission Employee
        BasePlusCommissionEmployee baseEmployee = new BasePlusCommissionEmployee("sara", "Tanta", 123, 2000.0, 5, 800.0);
        baseEmployee.DisplayAllDetails();
        baseEmployee.DisplayEarning();
    }
}