package models;

public enum EventCategory {
    FESTA("Festa"),
    EVENTO_ESPORTIVO("Evento Esportivo"),
    SHOW("Show"),
    CULTURAL("Cultural"),
    GASTRONOMICO("Gastronômico"),
    EDUCACIONAL("Educacional"),
    CORPORATIVO("Corporativo");

    private final String displayName;

    EventCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static EventCategory fromInt(int index) {
        EventCategory[] categories = EventCategory.values();
        if (index >= 0 && index < categories.length) {
            return categories[index];
        }
        return null;
    }

    public static void displayAll() {
        EventCategory[] categories = EventCategory.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i].getDisplayName());
        }
    }
}
