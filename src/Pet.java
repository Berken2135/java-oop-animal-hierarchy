interface Pet {
    // Beslenme davranışını tanımlayan bir metot.
    // Bu metot, bir evcil hayvanın nasıl beslendiğini uygulamak için alt sınıflar tarafından doldurulmalıdır.
    void feed();

    // Bakım (tımar) davranışını tanımlayan bir metot.
    // Bu metot, bir evcil hayvanın nasıl tımar edildiğini uygulamak için alt sınıflar tarafından doldurulmalıdır.
    void groom();
}