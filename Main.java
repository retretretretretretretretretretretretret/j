public class Main {
    public static void main(String[] args) {
        Car[] cars = new Car[] {
            new Car(1, "t", "t200", 2015, "White", 120.0, "A111AA"),
            new Car(2, "h", "t300", 2012, "Black", 90.0, "B222BB"),
            new Car(3, "t", "t200", 2018, "Blue", 180.0, "C333CC")
        };

        Car[] t = getCarByBrend(cars, "t");
        System.out.println("t count: " + t.length);
    }

    public static Car[] getCarByBrend(Car[] cars, String brend) {
        java.util.List<Car> list = new java.util.ArrayList<>();
        for (Car c : cars) {
            if (c.getBrand().equalsIgnoreCase(brend)) {
                list.add(c);
            }
        }
        return list.toArray(new Car[0]);
    }
}
