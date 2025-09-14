class Truck extends Vehicle {
    public Truck(String modelName, int wheelsCount) {
        super(modelName, wheelsCount);
    }

    @Override
    public void updateTyre() {
        System.out.println("Меняем покрышку на грузовике " + getModelName());
    }

    @Override
    public void checkEngine() {
        System.out.println("Проверяем двигатель грузовика " + getModelName());
    }
}

