package projekt.plants;
import projekt.Organizm;
import projekt.Swiat;
import java.awt.*;

public class WilczeJagody extends Roslina {
    public WilczeJagody(int x, int y, Swiat swiat) {
        super(99, x, y, swiat, 'J', new Color(51,153, 255));
    }

    @Override
    public boolean kolizja(Organizm inny) {
        System.out.println(inny.getClass().getSimpleName() + " zginął.");
        swiat.usunOrganizm(inny);
        return true;
    }
}
