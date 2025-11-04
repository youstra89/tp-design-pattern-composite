public class File extends Composante {
    private int level = 0;

    public File(String name) {
        super(name);
    }

    @Override
    public void afficher() {
        System.out.println(getTab() + "- File: " + name);
    }
}
