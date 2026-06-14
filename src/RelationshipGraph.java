import java.util.ArrayList;
import java.util.HashMap;

public class RelationshipGraph {
    private HashMap<String, ArrayList<String>> graph;

    public RelationshipGraph() {
        graph = new HashMap<>();
    }

    public void addRelationship(String person1, String person2) {

        graph.putIfAbsent(person1, new ArrayList<>());
        graph.putIfAbsent(person2, new ArrayList<>());

        graph.get(person1).add(person2);
        graph.get(person2).add(person1);
    }

    public void displayRelationships() {

        System.out.println("\n===== SUSPECT RELATIONSHIPS =====");

        for (String person : graph.keySet()) {
            System.out.println(person + " -> " + graph.get(person));
        }
    }
}