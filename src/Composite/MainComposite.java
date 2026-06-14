package Composite;

import java.util.Locale;

public class MainComposite {public static void main(String[] args) {
    final long MB = 1024 * 1024;

    Directory root = new Directory("root");

    Directory docs = new Directory("docs");
    docs.add(new File("projeto.pdf", 2 * MB));
    docs.add(new File("relatorio.docx", 1 * MB));

    Directory fotos = new Directory("fotos");
    fotos.add(new File("vacacao.jpg", 3 * MB));

    Directory familia = new Directory("familia");
    familia.add(new File("casal.jpg", 2 * MB));
    familia.add(new File("filhos.jpg", 1 * MB));

    fotos.add(familia);

    root.add(docs);
    root.add(fotos);
    root.add(new File("readme.txt", (long)(0.5 * MB)));

    root.display("");

    System.out.println();
    System.out.printf(Locale.US, "Tamanho total: %.1f MB%n", root.getSize() / (double)MB);
    System.out.printf(Locale.US, "Tamanho da pasta 'docs': %.1f MB%n", docs.getSize() / (double)MB);
    System.out.printf(Locale.US, "Tamanho da pasta 'familia': %.1f MB%n", familia.getSize() / (double)MB);
}
}
