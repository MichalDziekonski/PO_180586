public class NonBlankValidator extends Main.Validator implements Validator {

    @Override
    public boolean isValid(String text) {
        return text != null && !text.isBlank();
    }
}
