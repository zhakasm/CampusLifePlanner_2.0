public abstract class PlanItem {

    private String title;
    private int estimatedHours;
    private int daysUntil;
    private boolean completed;

    public PlanItem(String title, int estimatedHours, int daysUntil) {
        this.title = title;
        this.estimatedHours = estimatedHours;
        this.daysUntil = daysUntil;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public int getDaysUntil() {
        return daysUntil;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public int urgencyLevel() {
        if (completed) return 0;
        return Math.max(0, 5 - daysUntil);
    }

    public abstract String getCategory();

    @Override
    public String toString() {
        return getCategory() +
                "{title='" + title +
                "', estHours=" + estimatedHours +
                ", daysUntil=" + daysUntil +
                ", completed=" + completed + "}";
    }
}