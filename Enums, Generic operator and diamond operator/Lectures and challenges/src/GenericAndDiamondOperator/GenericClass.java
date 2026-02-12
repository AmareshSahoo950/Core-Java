package GenericAndDiamondOperator;

class GenericClass<T> {

    private T value;

    public GenericClass(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T argument) {
        this.value = argument;
    }
}
