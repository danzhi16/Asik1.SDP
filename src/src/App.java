public class App {
    public Truck buy() {
        return Truck.builder()
                .owner("TOO Jambyl oblysy")
                .plateNumber("777LOL04")
                .year(2022)
                .loadCapacity(4000)
                .price(4500000).build();


    }
    public Truck sell() {
        return Truck.builder()
                .owner("TOO AstanaTrans")
                .plateNumber("123ABC02")
                .year(2020)
                .loadCapacity(3000)
                .price(3500000)
                .mileage(150000).build();

    }
}
