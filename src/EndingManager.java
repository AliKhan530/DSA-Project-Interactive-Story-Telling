public class EndingManager {
    public void showEnding(String endingType) {

        System.out.println("\n================================");

        switch (endingType) {

            case "GOOD":
                System.out.println("CASE SOLVED!");
                System.out.println("You identified the real criminal and saved the city.");
                break;

            case "BAD":
                System.out.println("WRONG ARREST!");
                System.out.println("An innocent suspect was arrested.");
                break;

            case "ESCAPE":
                System.out.println("CRIMINAL ESCAPED!");
                System.out.println("The real criminal escaped justice.");
                break;

            case "SECRET":
                System.out.println("SECRET ENDING!");
                System.out.println("You uncovered the mastermind behind the crime.");
                break;

            default:
                System.out.println("Investigation Finished.");
        }

        System.out.println("================================");
    }
}