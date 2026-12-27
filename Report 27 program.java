class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }

    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.showType();

        Bike bike = new Bike();
        bike.start();
        bike.showType();

        Truck truck = new Truck();
        truck.start();
        truck.showType();
    }
}

class Car extends Vehicle {
    void showType() {
        System.out.println("This is a Car with 4 wheels.");
    }
}

class Bike extends Vehicle {
    void showType() {
        System.out.println("This is a Bike with 2 wheels.");
    }
}

class Truck extends Vehicle {
    void showType() {
        System.out.println("This is a Truck for heavy loads.");
    }
}
