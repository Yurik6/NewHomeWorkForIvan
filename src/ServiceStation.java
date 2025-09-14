class ServiceStation {
    public void check(Car car) {
        car.updateTyre();
        car.checkEngine();
    }

    public void check(Truck truck) {
        truck.updateTyre();
        truck.checkEngine();
    }

    public void check(Bicycle bicycle) {
        bicycle.updateTyre();
        bicycle.checkEngine();
    }
}
