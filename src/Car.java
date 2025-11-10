public class Car {
    public Car(String model, String color, long aLong, int year) {
        this.model = model;
        this.aLong = aLong;
        this.year = year;
        this.color = color;
    }

    private long aLong;
    private String model;
    private String color;
    private int year;

    public Car(long id, String model) {

    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public long getaLong() {
        return aLong;
    }

    public void setaLong(long aLong) {
        this.aLong = aLong;
    }
}

