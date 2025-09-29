public interface ICardValidationStrategy {
    boolean validateCard(String cardNumber, String pin);
}
