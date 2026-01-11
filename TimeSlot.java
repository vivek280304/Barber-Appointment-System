public enum TimeSlot {

    TIME10_00("10:00-10:30"),
    TIME10_30("10:30-11:00"),
    TIME11_00("11:00-11:30"),
    TIME11_30("11:30-12:00");

    private final String Slot;

    TimeSlot(String slot) {
        this.Slot = slot;
    }

    public String getSlot() {
        return Slot;
    }
}
