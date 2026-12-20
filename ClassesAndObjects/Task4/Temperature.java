public class Temperature {
    private String city;
    private int value;

    public Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    public String getCity() {
        return city;
    }

    public int getTemperature() {
        return value;
    }

    @Override
    public String toString() {
        return city + " " + value;
    }
}
