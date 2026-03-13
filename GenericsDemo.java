class GenericClass<T> {
    T value;

    void setValue(T value) {
        this.value = value;
    }

    void display() {
        System.out.println("Stored value: " + value);
    }
}

public class GenericsDemo {
    public static void main(String[] args) {

        GenericClass<Integer> obj1 = new GenericClass<>();
        obj1.setValue(100);
        obj1.display();

        GenericClass<String> obj2 = new GenericClass<>();
        obj2.setValue("Hello Java");
        obj2.display();
    }
}