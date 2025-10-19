package lab2;

import java.util.Date;

public class Owner extends Person {
    private String driverLicenseNumber;
    private String contactNumber;

    public Owner(String name, String surname, Date birthdate, String driverLicenseNumber, String contactNumber) {
        super(name, surname, birthdate);
        this.driverLicenseNumber = driverLicenseNumber;
        this.contactNumber = contactNumber;
    }

    public String getDriverLicenseNumber() {
        return driverLicenseNumber;
    }

    public void setDriverLicenseNumber(String driverLicenseNumber) {
        this.driverLicenseNumber = driverLicenseNumber;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Водійське посвідчення: " + driverLicenseNumber +
                ", Контактний номер: " + contactNumber;
    }
}
