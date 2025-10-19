package lab1;
import java.util.Date;
import java.util.GregorianCalendar;

public class Main {
    public static void main(String[] args) {
        // Створення власників
        Person p1 = new Person("Іван", "Петренко", new GregorianCalendar(1990, 5, 14).getTime());
        Person p2 = new Person("Олена", "Іваненко", new GregorianCalendar(1985, 10, 3).getTime());

        // Створення автомобілів
        Car car1 = new Car("Toyota Camry", CarType.SEDAN, p1);
        Car car2 = new Car("BMW X5", CarType.SUV, p2);

        // Додавання послуг
        car1.addService(new Service("Заміна масла", 1200.50, new Date()));
        car1.addService(new Service("Мийка", 300.00, new Date()));

        car2.addService(new Service("Діагностика", 800.00, new Date()));
        car2.addService(new Service("Заміна гальм", 2500.00, new Date()));

        // Виведення повної інформації
        car1.printFullInfo();
        car2.printFullInfo();

        // Зміна даних через setter
        p1.setSurname("Коваленко");

        // Виведення скороченої інформації
        car1.printShortInfo();
        car2.printShortInfo();
    }
}
