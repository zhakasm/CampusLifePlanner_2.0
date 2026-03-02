import java.util.ArrayList;

public class CampusLifeApp {

    public static void main(String[] args) {

        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course math = new Course("Discrete Math", "Dr. Kim", 5);

        ArrayList<PlanItem> items = new ArrayList<>();

        items.add(new Assignment("Lab 3", oop, 3, 1));
        items.add(new Assignment("Project", oop, 6, 7));
        items.add(new ExamPreparation("Midterm Review", math, 5, 4));
        items.add(new ClubEvent("Debate Club Meeting", 2, 0));

        System.out.println("=== ALL PLAN ITEMS ===");
        for (PlanItem item : items) {
            System.out.println(item +
                    " | Urgency: " + item.urgencyLevel());
        }

        // Mark one as completed
        items.get(0).markCompleted();

        System.out.println("\n=== AFTER COMPLETION ===");
        System.out.println(items.get(0) +
                " | Urgency: " + items.get(0).urgencyLevel());

        // Total remaining hours
        int totalHours = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalHours += item.getEstimatedHours();
            }
        }

        System.out.println("\nTotal remaining hours: " + totalHours);

        // Most urgent activity
        PlanItem mostUrgent = null;
        int maxUrgency = -1;

        for (PlanItem item : items) {
            if (item.urgencyLevel() > maxUrgency) {
                maxUrgency = item.urgencyLevel();
                mostUrgent = item;
            }
        }

        System.out.println("\nMost urgent item:");
        System.out.println(mostUrgent +
                " | Urgency: " + maxUrgency);
    }
}