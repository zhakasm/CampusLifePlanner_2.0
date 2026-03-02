public class ClubEvent extends PlanItem {

    public ClubEvent(String title, int estimatedHours, int daysUntil) {
        super(title, estimatedHours, daysUntil);
    }

    @Override
    public int urgencyLevel() {
        if (isCompleted()) return 0;
        return getDaysUntil() == 0 ? 9 : 2;
    }

    @Override
    public String getCategory() {
        return "ClubEvent";
    }
}