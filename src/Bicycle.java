class Bicycle extends Vehicle {
    public Bicycle(String modelName, int wheelsCount) {
        super(modelName, wheelsCount);
    }

    @Override
    public void updateTyre() {
        System.out.println("Меняем покрышку на велосипеде " + getModelName());
    }

    @Override
    public void checkEngine() {
        System.out.println("Проверка двигателя не требуется для велосипеда " + getModelName());
    }
}
