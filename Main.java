public class Main {
    public static void main(String[] args) {
        Animales animal1 = new Animales("Tigre", 3);
        animal1.hacerSonido();

        Raza animal2 = new Raza("Vaca", 4, "De campo");
        animal2.hacerSonido();
    }
    
}
