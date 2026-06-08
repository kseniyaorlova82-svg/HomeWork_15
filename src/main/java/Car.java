import java.util.Objects;

public class Car implements Comparable<Car> {

    private String model;
    private int year;
    private int regNumber;

    public Car(String model, int year, int regNumber) {
        this.model = model;
        this.year = year;
        this.regNumber = regNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return regNumber == car.regNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(regNumber);
    }

    @Override
    public int compareTo(Car other) {
        int res = this.model.compareToIgnoreCase(other.model);

        if (res == 0) {
            res = Integer.compare(this.year, other.year);
        }

        if (res == 0) {
            res = Integer.compare(this.regNumber, other.regNumber);
        }

        return res;
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", year=" + year +
                ", regNumber=" + regNumber +
                '}';
    }
}
