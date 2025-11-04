public class AppComposite {
    public static void main(String[] args) {
        Folder root = new Folder("Root");
        Folder folder1 = new Folder("Folder 1");
        Folder folder2 = new Folder("Folder 2");
        Composante file1 = new File("File 1");
        Composante file2 = new File("File 2");
        root.add(folder1);
        root.add(folder2);
        folder1.add(file1);
        folder2.add(file2);
        Folder folder3 = (Folder) folder2.add(new Folder("Folder 3"));
        Folder folder4 = (Folder) folder3.add(new Folder("Folder 4"));
        folder4.add(new File("text.txt"));
        root.afficher();
    }
}
