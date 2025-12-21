package session11;

public class Vehicles {
    private String brand;
    private String model;
    private int year;

    public Vehicles(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    //gettere si settere
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    //afisare


    public String getDetails() {
        return "Vehicles{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                '}';
    }
}

class Car extends Vehicles {

    private int nrDoors;

    public Car(String brand, String model, int year, int nrDoors) {
        super(brand, model, year);
        this.nrDoors = nrDoors;
    }

    public int getNrDoors() {
        return nrDoors;
    }

    public void setNrDoors(int nrDoors) {
        this.nrDoors = nrDoors;
    }

    @Override
    public String toString() {
        return "Car{" +
                "nrDoors=" + nrDoors +
                '}';
    }
}

class ElectricCar extends Car{
    private int improvedBattery;

    public ElectricCar(String brand, String model, int year, int nrDoors, int improvedBattery){
        super(brand, model, year, nrDoors);
        this.improvedBattery = improvedBattery;
    }

    public int getImprovedBattery() {
        return improvedBattery;
    }

    public void setImprovedBattery(int improvedBattery) {
        this.improvedBattery = improvedBattery;
    }

    @Override
    public String toString() {
        return "ElectricCar{" +
                "improvedBattery=" + improvedBattery +
                '}';
    }
}

//demonstram mostenirea ierarhica
class Truck extends Vehicles{
    private int improvedCapacity;

    public Truck(String brand, String model, int year, int improvedCapacity) {
        super(brand, model, year);
        this.improvedCapacity = improvedCapacity;
    }

    public int getImprovedCapacity() {
        return improvedCapacity;
    }

    public void setImprovedCapacity(int improvedCapacity) {
        this.improvedCapacity = improvedCapacity;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "improvedCapacity=" + improvedCapacity +
                '}';
    }
}


class MainVehicles{
    public static void main(String[] args) {
        Car c1 = new Car("BMW", "e39", 2001, 4);

        System.out.println(c1.getBrand());
        System.out.println(c1.getModel());
        System.out.println(c1.getYear());
        System.out.println(c1.getNrDoors());

        System.out.println(c1.getDetails());
        System.out.println(c1.toString());


        ElectricCar ec1 = new ElectricCar("Tesla", "X", 2018, 4, 2000);
        System.out.println(ec1.toString());
        System.out.println(ec1.getDetails());
        //System.out.println(ec1.super.to);

    }
}





