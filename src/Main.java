public class Main {
    public static void main(String[] args) {

        Father f = new Father("Md kamal udding", 55, "Father", "Businessman");
        Mother m = new Mother("Mrs. Karim", 48, "Mother", "Cooking");

        Brother b1 = new Brother("Rahim", 25, "Brother", "Engineer");
        Brother b2 = new Brother("Karim Jr.", 22, "Brother", "Student");
        Brother b3 = new Brother("Salam", 18, "Brother", "College Student");

        SisterInLaw sil = new SisterInLaw("Nusrat", 26, "Sister-in-law", "Home Management");

        f.displayInfo("Head of the family");
        f.performRole();
        f.takeCare();
        f.contribute();

        System.out.println();

        m.displayInfo();
        m.performRole();
        m.takeCare();
        m.contribute();

        System.out.println();

        b1.displayInfo();
        b2.displayInfo();
        b3.displayInfo();

        System.out.println();

        sil.displayInfo();
        sil.performRole();
        sil.takeCare();
        sil.contribute();

        System.out.println("\nIs youngest brother adult? " + b3.isAdult());

        learnCSE();
    }

    public static void learnCSE() {
        System.out.println("\nWhat I learned in CSE:");
        System.out.println("I learned OOP, problem solving, and software development.");
    }
}