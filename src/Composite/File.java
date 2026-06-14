package Composite;


import java.util.Locale;

public class File implements FileSystemComponent {
    private String name;
    private long sizeInBytes;

    public File(String name, long sizeInBytes) {
        this.name = name;
        this.sizeInBytes = sizeInBytes;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        return sizeInBytes;
    }

    @Override
    public void display(String indentation) {
        double sizeInMB = sizeInBytes / (1024.0 * 1024.0);
        System.out.printf(Locale.US, "%s%s (%.1f MB)%n", indentation, name, sizeInMB);
    }

    @Override
    public void add(FileSystemComponent component) {
        throw new UnsupportedOperationException("Não é possível adicionar um componente a um arquivo.");
    }

    @Override
    public void remove(FileSystemComponent component) {
        throw new UnsupportedOperationException("Não é possível remover um componente de um arquivo.");
    }
}