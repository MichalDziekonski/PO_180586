public class Main {
    public void validateNames(String[] names) {
        class NameValidator {
            public boolean isValid(String name) {
                return name != null && !name.isBlank() && name.trim().length() >= 3;
            }
        }

        NameValidator validator = new NameValidator();

        for (String name : names) {
            if (validator.isValid(name)) {
                System.out.println("Poprawna: " + name);
            } else {
                System.out.println("Niepoprawna: " + name);
            }
        }
    }

    public abstract static class Validator {
        public abstract boolean isValid(
                String value
        );
    }

    static void main(String[] args) {
        //zad1();
        //zad2();
        //zad3();
        //zad4();
        /*Main app = new Main();
        String[] sampleNames = {"Michal", "Al", "", "   ", null, "Jan"};
        app.validateNames(sampleNames);*/
        //zad6();
        /*Validator o1 = new Validator() {
            @Override
            public boolean isValid(String value) {
                if (value == null) {
                    return false;
                }

                int atIndex = value.indexOf('@');
                if (atIndex == -1) {
                    return false;
                }

                int dotAfterAtIndex = value.indexOf('.', atIndex);
                return dotAfterAtIndex != -1;
            }
        };
        System.out.println(o1.isValid("jan.kowalski@domena.pl"));
        System.out.println(o1.isValid("jan.kowalski@domena"));*/
        //zad8();
        //zad9();
        zad10();
    }

    static void zad1() {
        Computer.Specyfication o1 = new Computer.Specyfication(32, 1024, "i7-13200");
        o1.print();
    }

    static void zad2() {
        BankAccount o1 = new BankAccount("Michal", 1000);
        BankAccount o2 = new BankAccount("Jan", 2000);
        BankAccount.Transaction t1 = o1.new Transaction(250);
        BankAccount.Transaction t2 = o2.new Transaction(200);
        t1.print();
        t2.print();
    }

    static void zad3() {
        Company o1 = new Company("Microsoft");
        Company.Department d1 = o1.new Department("Cyber-security");
        d1.printNames();
    }

    static void zad4() {

    }

    static void zad6() {
        Final o1 = new Final();
        System.out.println(o1.minimumLength);
    }

    static void zad8() {
        Button button = new Button();

        button.setClickListener(new ClickListener() {
            @Override
            public void onClick() {
                System.out.println("Przycisk został kliknięty!");
            }
        });

        button.click();
    }

    static void zad9() {
        Task task = new Task() {
            private int counter = 0;

            @Override
            public void execute() {
                counter++;
                System.out.println("Aktualna wartość licznika: " + counter);
            }
        };

        for (int i = 0; i < 5; i++) {
            task.execute();
        }
    }

    static void zad10() {
        Validator o1 = new NonBlankValidator();

        System.out.println(o1.isValid("abc"));
        System.out.println(o1.isValid(""));
    }
}
