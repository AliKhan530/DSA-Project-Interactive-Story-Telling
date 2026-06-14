public class Main {
    public static void main(String[] args) {

        SuspectManager suspectManager = new SuspectManager();

        EventManager eventManager = new EventManager();

        RelationshipGraph graph = new RelationshipGraph();

        InvestigationEngine engine = new InvestigationEngine();

        eventManager.addEvent("Visit Crime Scene");
        eventManager.addEvent("Interview Witness");
        eventManager.addEvent("Analyze Evidence");
        eventManager.addEvent("Identify Criminal");

        graph.addRelationship("John", "Sarah");
        graph.addRelationship("John", "David");
        graph.addRelationship("David", "Mike");

        suspectManager.displaySuspects();

        eventManager.displayEvents();

        graph.displayRelationships();

        engine.startInvestigation();
    }
}