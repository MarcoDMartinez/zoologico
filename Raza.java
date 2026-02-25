public class Raza extends Animales{

    protected String raza;

    public Raza(String nombre, int edad, String raza){

        super(nombre, edad);
        this.raza = raza;

    }

    @Override
        public void hacerSonido(){

        System.out.println("Nomrbre: "+ this.nombre);
        System.out.println("Edad: "+ this.edad);
        System.out.println("Raza: "+ this.raza);
        System.out.println("El animal hace un sonido.");
        
         }
    
}
