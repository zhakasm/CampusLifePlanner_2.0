public class ExamPreparation extends PlanItem {

    private Course course;

    public ExamPreparation(String title, Course course, int estimatedHours, int daysUntil) {
        super(title, estimatedHours, daysUntil);
        this.course = course;
    }

    @Override
    public int urgencyLevel() {
        if (isCompleted()) return 0;
        return getDaysUntil() <= 5 ? 8 : 4;
    }

    @Override
    public String getCategory() {
        return "ExamPrep (" + course.getName() + ")";
    }
}