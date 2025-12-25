public class FoodNotAvailableException extends Exception {
    // FoodNotAvailableException sınıfı, Exception sınıfından türetilen özel bir istisna sınıfıdır.

    // Constructor: Özel istisna mesajını almak için kullanılır.
    public FoodNotAvailableException(String message) {
        // Exception sınıfının yapıcı metodunu çağırıyoruz ve gelen mesajı aktarıyoruz.
        super(message);
    }
}