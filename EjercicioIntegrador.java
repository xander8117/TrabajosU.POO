package Lógica;

public class EjercicioIntegrador {

    public static void main(String[] args) {
        
        Squirtle squirtle = new Squirtle ();
        Charmander charmander = new Charmander();
        Pikachu pikachu = new Pikachu();
        Bulbasur bulbasur = new Bulbasur();
        
        squirtle.atacarAranazo();
        squirtle.atacarHidrobomba();
        charmander.atacarAranazo();
        charmander.atacarLanzallamas();
        bulbasur.atacarAranazo();
        bulbasur.atacarDrenaje();
        pikachu.atacarAranazo();
        pikachu.atacarImpactrueno();
        
    }
    
}
