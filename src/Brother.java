class Brother extends FamilyMember implements Responsibilities {
    private String profession;

    public Brother(String name, int age, String relation, String profession) {
        super(name, age, relation);
        this.profession = profession;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Profession: " + profession);
    }

    @Override
    void performRole() {
        System.out.println("Brother studies or works.");
    }

    @Override
    public void takeCare() {
        System.out.println("Brother supports family members.");
    }

    @Override
    public void contribute() {
        System.out.println("Brother contributes through work/study.");
    }
}