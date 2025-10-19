package lab2;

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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Модель: ").append(model)
                .append(", Тип: ").append(carType)
                .append("\nВласник: ").append(owner)
                .append("\nПослуги:\n");
        for (Service s : services) {
            sb.append("   - ").append(s).append("\n");
        }
        sb.append("Загальна вартість послуг: ").append(getTotalServiceCost());
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Car)) return false;
        Car other = (Car) obj;
        return model.equals(other.model) && carType == other.carType;
    }
}
