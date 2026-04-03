class FamilyMember extends PersonRole {
    private String name;
    private int age;
    private String relation;

    // Default constructor
    public FamilyMember() {
        name = "Unknown";
        age = 0;
        relation = "Unknown";
    }

    // Parameterized constructor
    public FamilyMember(String name, int age, String relation) {
        this.name = name;
        this.age = age;
        this.relation = relation;
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getRelation() { return relation; }

    // Method Overloading
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Relation: " + relation);
    }

    public void displayInfo(String msg) {
        displayInfo();
        System.out.println("Message: " + msg);
    }

    // Non-void method
    public boolean isAdult() {
        return age >= 18;
    }

    // Abstract method implementation
    void performRole() {
        System.out.println("General family role");
    }
}