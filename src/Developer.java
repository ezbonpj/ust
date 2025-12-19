class Developer extends Employee {
    String lang;

    // Constructor
    public Developer(String name, int employeeID, double salary, String lang) {
        super(name, employeeID, salary); // calling base class constructor
        this.lang = lang;
    }



    void displayDetails() {
        super.displayDetails();
        System.out.println("Programming Language: " + lang);
    }
}
