final class Bird extends Animal {
    // Bird (Kuş) sınıfının yapıcı metodu (constructor).
    // Parametreler:
    // - name: Kuşun adı.
    // - age: Kuşun yaşı.
    // - weight: Kuşun ağırlığı.
    // - height: Kuşun yüksekliği.
    public Bird(String name, int age, double weight, double height) {
        // Üst sınıf (Animal) yapıcısını çağırarak özellikleri başlatıyoruz.
        super(name, age, weight, height);
    }

    // Kuşun ses çıkarmasını simüle eden bir metot.
    @Override
    public void makeSound() {
        // Kuşun sesi "Tweet!" olarak ekrana yazdırılıyor.
        System.out.println("Tweet!");
    }

    // Kuşun uçmasını simüle eden bir metot.
    public void fly() {
        // Kuşun adıyla birlikte uçma mesajı ekrana yazdırılıyor.
        System.out.println(name + " is flying!");
    }
}
