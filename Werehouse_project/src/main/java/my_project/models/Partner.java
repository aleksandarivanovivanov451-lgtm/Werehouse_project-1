package my_project.models;

public class Partner {
    private String id;
    private String name;
    private String bulstat;     // ЕИК / Булстат
    private String address;

    public Partner(String id, String name, String bulstat, String address) {
        this.id = id;
        this.name = name;
        this.bulstat = bulstat;
        this.address = address;
    }

    public String getId() {return id;}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public String getBulstat() {return bulstat;}

    public String getAddress() {return address;}

    public void setAddress(String address) {this.address = address;}

    @Override
    public String toString() {
        return name + " (ЕИК: " + bulstat + ")";
    }
}
