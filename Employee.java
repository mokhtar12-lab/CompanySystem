

enum Gender { Male, Female }

public abstract class Employee implements Displayable{
    protected String NAME;
    protected String ADDRESS;
    protected int SSN;
    Gender SEX;


    // Constructor
    public Employee(){}
    public Employee ( String name, String address, int ssn) {
        NAME = name;
        ADDRESS = address;
        SSN = ssn;
    }
    // -----------------------------------------------

    // Abstract Method
    public abstract double Earning();

    // Setters
    public void SetName(String n) {
        NAME = n;
    }
    public void SetAddress( String address ){
        ADDRESS = address;
    }
    public void SetSSN( int ssn ) {
        SSN = ssn;
    }
    // -----------------------------------------------

    // Getters 
    public String GetName() {
        return NAME;
    }
    public String GetAddress() {
        return ADDRESS;
    }
    public int GetSSN() {
        return SSN;
    }
    // -----------------------------------------------

} 