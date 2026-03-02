public class Assignment extends PlanItem {

    private Course course;

    public Assignment(String title, Course course, int estimatedHours, int daysUntil) {
        super(title, estimatedHours, daysUntil);
        this.course = course;
    }

    public Course getCourse() {
        return course;
    }

    @Override
    public int urgencyLevel() {
        if (isCompleted()) return 0;
        return getDaysUntil() <= 2 ? 10 : 3;
    }

    @Override
    public String getCategory() {
        return "Assignment (" + course.getName() + ")";
    }
}
