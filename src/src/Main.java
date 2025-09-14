public class Main {
    public static void main(String[] args) {
        App app = new App();
        Truck bought = app.buy();
        Truck sold = app.sell();

        System.out.println("Bought Truck:");
        System.out.println("Owner: " + bought.getOwner());
        System.out.println("Plate: " + bought.getPlateNumber());
        System.out.println("Year: " + bought.getYear());
        System.out.println("Load Capacity: " + bought.getLoadCapacity());
        System.out.println("Price: " + bought.getPrice());
        System.out.println("Mileage:" + bought.getMileage());


        System.out.println("\nSold Truck:");
        System.out.println("Owner: " + sold.getOwner());
        System.out.println("Plate: " + sold.getPlateNumber());
        System.out.println("Year: " + sold.getYear());
        System.out.println("Load Capacity: " + sold.getLoadCapacity());
        System.out.println("Price: " + sold.getPrice());
        System.out.println("Mileage:" + sold.getMileage());

    }
}
