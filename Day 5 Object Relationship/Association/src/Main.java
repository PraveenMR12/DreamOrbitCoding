import org.dorbit.Aggregation.Country;
import org.dorbit.Aggregation.Player;
import org.dorbit.composition.Vehicle;

public class Main {
    public static void main(String[] args) {
        //Aggregation: Objects Country and Player are loosely coupled
        Country country = new Country("India");
        Player p1 = new Player("Sudin", "Cricket");
        Player p2 = new Player("Prajwal","Football");
        country.getPlayer().add(p1);
        country.getPlayer().add(p2);

        //Composition: Objects Vehicle and Engine are tightly coupled
        Vehicle v1 = new Vehicle("Car");
    }
}
