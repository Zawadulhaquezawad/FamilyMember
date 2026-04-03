class Mother extends FamilyMember implements Responsibilities {
    private String skill;

    public Mother(String name, int age, String relation, String skill) {
        super(name, age, relation);
        this.skill = skill;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Skill: " + skill);
    }

    @Override
    void performRole() {
        System.out.println("Mother manages home and family.");
    }

    @Override
    public void takeCare() {
        System.out.println("Mother takes care of everyone.");
    }

    @Override
    public void contribute() {
        System.out.println("Mother contributes through household work.");
    }
}