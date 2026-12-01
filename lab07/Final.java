public class Final {
    int minimumLength = 5;
    //minimumLength = 10 //Pomimo braku deklaracji final zmienna jest taktowana jak zmienna tego typu i nie można zmienić jej wartość

    class Validator {

        public boolean isValid(
                String value
        ) {
            return value != null
                    && value.length()
                    >= minimumLength;
        }
    }
}
