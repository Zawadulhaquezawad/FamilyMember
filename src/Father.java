class Father extends FamilyMember implements Responsibilities {
    private String occupation;

    public Father(String name, int age, String relation, String occupation) {
        super(name, age, relation);
        this.occupation = occupation;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Occupation: " + occupation);
    }

    @Override
    void performRole() {
        System.out.println("Father leads and supports the family.");
    }

    @Override
    public void takeCare() {
        System.out.println("Father takes care of responsibilities.");
    }

    @Override
    public void contribute() {
        System.out.println("Father contributes financially.");
    }
}