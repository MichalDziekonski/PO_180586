public class PasswordValidator {

    public class ValidationResult {
        private boolean valid;
        private String message;

        public ValidationResult(String message, boolean valid) {
            this.message = message;
            this.valid = valid;
        }
    }
}
