class Car extends Vehicle {
    public Car(String modelName, int wheelsCount) {
        super(modelName, wheelsCount);
    }

    @Override
    public void updateTyre() {
        System.out.println("Меняем покрышку на автомобиле " + getModelName());
    }

    @Override
    public void checkEngine() {
        System.out.println("Проверяем двигатель автомобиля " + getModelName());
    }
}
