import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class MainSetCars {

    public static void main(String[] args) {

        Car c1 = new Car("BMW", 2020, 101);
        Car c2 = new Car("Audi", 2024, 102);
        Car c3 = new Car("Mercedes", 2021, 103);
        Car c4 = new Car("Toyota", 2023, 104);
        Car c5 = new Car("Tesla", 2025, 105);
        Car c6 = new Car("Volkswagen", 2022, 106);
        Car c7 = new Car("Ford", 2016, 107);
        Car c8 = new Car("BMW", 2020, 108);
        Car c9 = new Car("BMW", 2026, 109);

        HashSet<Car> hset = new HashSet<>();

        hset.add(c1);
        hset.add(c2);
        hset.add(c3);
        hset.add(c4);
        hset.add(c5);
        hset.add(c6);
        hset.add(c7);
        hset.add(c8);
        hset.add(c9);

        printCarSet(hset);

        TreeSet<Car> tset = new TreeSet<>();

        tset.add(c1);
        tset.add(c2);
        tset.add(c3);
        tset.add(c4);
        tset.add(c5);
        tset.add(c6);
        tset.add(c7);
        tset.add(c8);
        tset.add(c9);

        printCarSet(tset);
    }

    private static void printCarSet(Set<Car> set) {
        for (Car car : set) {
            System.out.println(car);
        }

        System.out.println("******************************");
    }
}
