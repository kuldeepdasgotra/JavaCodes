class Animal {

    Animal reproduce() {
        System.out.println("Animal reproduces");
        return new Animal();
    }

    void sound(String name) {
        System.out.println(name + " makes a sound");
    }
}

class Dog extends Animal {

    @Override
    Dog reproduce() {
        System.out.println("Dog reproduces");
        return new Dog();
    }

    void sound(int times) {
        System.out.println("Dog barks " + times + " times");
    }
}

public class CovariantReturn {
    public static void main(String[] args) {

        Animal a = new Dog();
        Animal result1 = a.reproduce();

        Dog d = new Dog();
        Dog result2 = d.reproduce();

        d.sound("Dog");
        d.sound(3);
    }
}