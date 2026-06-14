import java.util.Scanner;
import java.util.Stack;

public class InvestigationEngine {

    private StoryNode root;
    private Stack<String> history;
    private EndingManager endingManager;

    public InvestigationEngine() {

        history = new Stack<>();
        endingManager = new EndingManager();

        buildStoryTree();
    }

    private void buildStoryTree() {

        root = new StoryNode(
                "A businessman has been murdered. Where do you want to start?");

        StoryNode crimeScene =
                new StoryNode("You visit the crime scene and discover a fingerprint.");

        StoryNode witness = new StoryNode("You interview a witness who seems nervous.");

        StoryNode john = new StoryNode("You decide to interrogate John.");

        StoryNode warehouse = new StoryNode("You search an abandoned warehouse.");

        StoryNode goodEnding = new StoryNode("GOOD ENDING");

        StoryNode badEnding = new StoryNode("BAD ENDING");

        StoryNode escapeEnding = new StoryNode("ESCAPE ENDING");

        StoryNode secretEnding = new StoryNode("SECRET ENDING");

        goodEnding.setEnding(true);
        badEnding.setEnding(true);
        escapeEnding.setEnding(true);
        secretEnding.setEnding(true);

        root.setOption1Text("Visit Crime Scene");
        root.setOption2Text("Interview Witness");

        root.setOption1(crimeScene);
        root.setOption2(witness);

        crimeScene.setOption1Text("Interrogate John");
        crimeScene.setOption2Text("Ignore Evidence");

        crimeScene.setOption1(john);
        crimeScene.setOption2(escapeEnding);

        witness.setOption1Text("Trust Witness");
        witness.setOption2Text("Search Warehouse");

        witness.setOption1(badEnding);
        witness.setOption2(warehouse);

        john.setOption1Text("Arrest John");
        john.setOption2Text("Investigate Further");

        john.setOption1(goodEnding);
        john.setOption2(secretEnding);

        warehouse.setOption1Text("Follow Hidden Clue");
        warehouse.setOption2Text("Leave Warehouse");

        warehouse.setOption1(secretEnding);
        warehouse.setOption2(escapeEnding);
    }

    public void startInvestigation() {

        Scanner input = new Scanner(System.in);

        StoryNode current = root;

        while (!current.isEnding()) {

            System.out.println("\n" + current.getStoryText());

            System.out.println("1. " + current.getOption1Text());
            System.out.println("2. " + current.getOption2Text());

            System.out.print("Enter Choice: ");

            int choice = input.nextInt();

            history.push(current.getStoryText());

            if (choice == 1) {
                current = current.getOption1();
            } else if (choice == 2) {
                current = current.getOption2();
            } else {
                System.out.println("Invalid Choice.");
            }
        }

        System.out.println("\nFinal Result: " + current.getStoryText());

        if (current.getStoryText().contains("GOOD")) {
            endingManager.showEnding("GOOD");
        }
        else if (current.getStoryText().contains("BAD")) {
            endingManager.showEnding("BAD");
        }
        else if (current.getStoryText().contains("ESCAPE")) {
            endingManager.showEnding("ESCAPE");
        }
        else {
            endingManager.showEnding("SECRET");
        }
        showHistory();
    }

    private void showHistory() {

        System.out.println("\n===== CHOICE HISTORY =====");
        while (!history.isEmpty()) {
            System.out.println(history.pop());
        }
    }
}
