package lab2;

import java.util.Date;
import java.util.GregorianCalendar;

public class Main {
    public static void main(String[] args) {
        // 1. Person
        Person person = new Person("Андрій", "Петренко", new GregorianCalendar(1992, 3, 12).getTime());

        // 2. Owner
        Owner owner = new Owner("Іван", "Коваленко", new GregorianCalendar(1987, 6, 23).getTime(),
                "DL1234567", "+380671234567");

        // 3. Dealer
        Dealer dealer = new Dealer("Марія", "Іваненко", new GregorianCalendar(1980, 1, 5).getTime(),
                "D-1001", "AutoTrade Group");

        Car car1 = new Car("Toyota Corolla", CarType.SEDAN, person);
        Car car2 = new Car("BMW X5", CarType.SUV, owner);
        Car car3 = new Car("Audi A4", CarType.SEDAN, dealer);

        car1.addService(new Service("Мийка", 300, new Date()));
        car1.addService(new Service("Заміна масла", 1200, new Date()));

        car2.addService(new Service("Ремонт підвіски", 5000, new Date()));

        car3.addService(new Service("Діагностика", 800, new Date()));
        car3.addService(new Service("Заміна шин", 2500, new Date()));

        System.out.println("=== Інформація про автомобілі ===");
        System.out.println(car1);
        System.out.println("----------------------------------");
        System.out.println(car2);
        System.out.println("----------------------------------");
        System.out.println(car3);
        System.out.println("----------------------------------");

        System.out.println("=== Порівняння ===");
        System.out.println("car1 == car2 ? " + car1.equals(car2));
        System.out.println("car1 == car3 ? " + car1.equals(car3));
        System.out.println("car2 == car3 ? " + car2.equals(car3));
    }
}
