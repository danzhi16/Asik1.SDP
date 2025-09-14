public class Truck {
    private final String owner;
    private final String plateNumber;
    private final int year;
    private final int loadCapacity;
    private final int price;
    private final int mileage;

    public Truck(String owner, String plateNumber, int year, int loadCapacity, int price, int mileage) {
        this.owner = owner;
        this.plateNumber = plateNumber;
        this.year = year;
        this.loadCapacity = loadCapacity;
        this.price = price;
        this.mileage = mileage;
    }

    public String getOwner() {
        return owner;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getYear() {
        return year;
    }

    public int getLoadCapacity() {
        return loadCapacity;
    }

    public int getPrice() {
        return price;
    }
    public int getMileage() {
        return mileage;
    }
    public static TruckBuilder builder() {
        return new TruckBuilder();
    }

    public static class TruckBuilder {
        private String owner;
        private String plateNumber;
        private int year;
        private int loadCapacity;
        private int price;
        private int mileage;

        public TruckBuilder owner(String owner) {
            this.owner = owner;
            return this;
        }
        public TruckBuilder plateNumber(String plateNumber) {
            this.plateNumber = plateNumber;
            return this;
        }
        public TruckBuilder year(int year) {
            this.year = year;
            return this;
        }
        public TruckBuilder loadCapacity(int loadCapacity) {
            this.loadCapacity = loadCapacity;
            return this;
        }
        public TruckBuilder price(int price) {
            this.price = price;
            return this;
        }
        public TruckBuilder mileage(int mileage) {
            this.mileage = mileage;
            return this;
        }
        public Truck build() {
            return new Truck(owner, plateNumber, year, loadCapacity, price, mileage);
        }
    }
}
