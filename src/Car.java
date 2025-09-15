public class Car {
    String model;
    String color;
    int year;

    public Car(String model, String color, int year) {
        this.color = color;
        this.model = model;
        this.year = year;
    }
    public void drive(){
        System.out.println("Car is driving");
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", color='" + color + '\'' +
                ", year=" + year +
                '}';
    }
}
