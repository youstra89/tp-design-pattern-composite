import java.util.ArrayList;
import java.util.List;

public class Folder extends Composante {
    List<Composante> composantes = new ArrayList<>();

    public Folder(String name) {
        super(name);
    }

    @Override
    public void afficher() {
        System.out.println(getTab() + "- Folder: " + name);
        for (Composante composante : composantes) {
            composante.afficher();
        }
    }

    public Composante add(Composante composante) {
        composantes.add(composante);
        composante.level = level + 1;
        return composante;
    }
}
