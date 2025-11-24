/**
 * Requirement 3: Implementer class for the Activity interface.
 * Represents a formal meeting within the organization.
 */
public class Meeting implements Activity {
    private String topic;
    private String date;
    private int durationMinutes;

    public Meeting(String topic, String date, int durationMinutes) {
        this.topic = topic;
        this.date = date;
        this.durationMinutes = durationMinutes;
    }

    @Override
    public void schedule() {
        System.out.println("--> Meeting scheduled: '" + topic + "' on " + date + " for " + durationMinutes + " minutes.");
    }

    @Override
    public String describe() {
        return "Formal discussion on the topic: " + topic;
    }

    // Getters for demonstration (optional)
    public String getTopic() { return topic; }
}