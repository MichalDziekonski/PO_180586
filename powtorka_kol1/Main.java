public class Main {
    static void main(String[] args) {
        //zad1();
        //zad3();
        //zad4();
        //zad8();
        //zad9();
        zad10();
    }

    static void show(Animal animal) {
        System.out.println("show Animal");
    }

    static void show(Dog dog) {
        System.out.println("show Dog");
    }

    static void zad1() {
        A object = new B();

        object.show(); // A -> B -> B.show
    }

    static void zad3() {
        Account o1 = new Account("Michal", 2000);
        o1.deposit(200);
    }

    static void zad4() {
        Student o1 = new Student("Michal", 180586);
        o1.identify();
    }

    static void zad6() {

    }

    static void zad7() {
        //class Car extends Engine Błędna lepsza by była relacja HAS-A
        //class Manager extends Employee Poprawna
        //class Order extends PaymentMethod Błędna lepsza by była relacja HAS-A
        //class Dog extends Animal Poprawna
        //class Computer extends Processor Błędna lepsza by była relacja HAS-A
    }

    static void zad8() {
        Box a = new Box(10);
        Box b = a;
        Box c = new Box(a.value);

        b.value = 20;
        c.value = 30;

        System.out.println(a.value);
        System.out.println(b.value);
        System.out.println(c.value);
        System.out.println(a == b);
        System.out.println(a == c);

        // 20 -> 20 -> 30 -> true -> false
    }

    static void zad9() {
        Animal animal = new Dog();

        show(animal);
        animal.sound();
    }

    static void zad10() {
        LibraryItem[] item = {
                new Book(1, "Wiedzmin", "Sapkowski"),
                new Magazine(2, "Cars", 30),
                new BoardGame(3, "szachy", 2)
        };

        Reservable o1 = new Reservable() {
            private boolean reversed = false;
            @Override
            public void reserve() {
                reversed = true;
            }

            @Override
            public boolean isReserved() {
                return reversed;
            }
        };

        System.out.println(LibraryItem.getNumberOfItems());

        for (LibraryItem items : item) {
            System.out.println(items.getInformation());
        }
    }
}
