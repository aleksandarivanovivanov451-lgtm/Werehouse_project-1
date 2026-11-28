package my_project.enums;

//Мерни единици за номенклатурите
public enum Unit {
    PCS("бр."),
    KG("кг."),
    LITER("л."),
    METER("м.");

    private final String label;

    Unit(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
