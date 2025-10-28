public class Main {
    public static void main(String[] args) {
        Car[] cars = new Car[] {
            new Car(1, "t", "t200", 2015, "White", 120.0, "A111AA"),
            new Car(2, "h", "t300", 2012, "Black", 90.0, "B222BB"),
            new Car(3, "t", "t200", 2018, "Blue", 180.0, "C333CC")
        };

        Car[] t = getCarByBrendAndYearOperational(cars, "t", 8);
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

    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        int curYear = java.time.Year.now().getValue();
        java.util.List<Car> list = new java.util.ArrayList<>();
        for (Car c : cars) {
            int age = curYear - c.getYear();
            if (c.getBrand().equalsIgnoreCase(brend) && age > years) {
		list.add(c);
            }
        }
        return list.toArray(new Car[0]);
    }
}
