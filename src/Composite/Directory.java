package Composite;
import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> children = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        long totalSize = 0;
        for (FileSystemComponent child : children) {
            totalSize += child.getSize(); // Chamada recursiva transparente!
        }
        return totalSize;
    }

    @Override
    public void add(FileSystemComponent component) {
        children.add(component);
    }

    @Override
    public void remove(FileSystemComponent component) {
        children.remove(component);
    }

    @Override
    public void display(String indentation) {
        System.out.println(indentation + name + "/");

        // Truque para formar a árvore visual: substituímos as ramificações antigas por espaços vazios
        // ou barras verticais para os próximos níveis, dependendo do galho da árvore.
        String nextIndentation = indentation.replace("├─ ", "│  ").replace("└─ ", "   ");

        for (int i = 0; i < children.size(); i++) {
            boolean isLast = (i == children.size() - 1);
            String connector = isLast ? "└─ " : "├─ ";
            children.get(i).display(nextIndentation + connector);
        }
    }
}
