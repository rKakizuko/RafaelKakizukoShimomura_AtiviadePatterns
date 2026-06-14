package Builder;

public class MainBuilder {
    public static void main(String[] args) {
        ComputadorBuilder builder = new ComputadorBuilder();
        Computador pcBasico = builder
                .setProcessador("Intel Core i5")
                .setRam("8GB")
                .setArmazenamento("256GB SSD")
                .build();

        Computador pcGamer = builder
                .setProcessador("Intel Core i9")
                .setRam("32GB")
                .setArmazenamento("1TB SSD")
                .setPlacaDeVideo("NVIDIA RTX 4070")
                .build();

        System.out.println("=== Computador Básico ===");
        System.out.println(pcBasico);

        System.out.println("\n=== Computador Gamer ===");
        System.out.println(pcGamer);
    }
}
