class SisterInLaw extends FamilyMember implements Responsibilities {
    private String responsibility;

    public SisterInLaw(String name, int age, String relation, String responsibility) {
        super(name, age, relation);
        this.responsibility = responsibility;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Responsibility: " + responsibility);
    }

    @Override
    void performRole() {
        System.out.println("Sister-in-law helps manage the family.");
    }

    @Override
    public void takeCare() {
        System.out.println("She takes care of family members.");
    }

    @Override
    public void contribute() {
        System.out.println("She contributes through support.");
    }
}