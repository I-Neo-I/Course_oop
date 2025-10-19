package lab1;
import java.util.ArrayList;
import java.util.List;

public class Car {
    private String model;
    private CarType carType;
    private Person owner;
    private List<Service> services;

    public Car(String model, CarType carType, Person owner) {
        this.model = model;
        this.carType = carType;
        this.owner = owner;
        this.services = new ArrayList<>();
    }

    // Методи
    public void addService(Service service) {
        services.add(service);
    }

    public double getTotalServiceCost() {
        double total = 0;
        for (Service s : services) {
            total += s.getPrice();
        }
        return total;
    }

    public void printFullInfo() {
        System.out.println("Модель: " + model);
        System.out.println("Тип: " + carType);
        System.out.println("Власник: " + owner);
        System.out.println("Послуги:");
        for (Service s : services) {
            System.out.println("  - " + s);
        }
        System.out.println("Загальна вартість послуг: " + getTotalServiceCost());
        System.out.println("---------------------------------------");
    }

    public void printShortInfo() {
        System.out.println("Модель: " + model +
                ", Власник: " + owner.getName() + " " + owner.getSurname() +
                ", Загальна вартість послуг: " + getTotalServiceCost());
    }

    // Getters і Setters
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public CarType getCarType() {
        return carType;
    }

    public void setCarType(CarType carType) {
        this.carType = carType;
    }

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }

    public List<Service> getServices() {
        return services;
    }
}
