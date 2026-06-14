package Builder;

public class ComputadorBuilder {
    private Computador computador;

    public ComputadorBuilder() {
        this.reset();
    }

    public ComputadorBuilder reset() {
        this.computador = new Computador();
        return this;
    }

    public ComputadorBuilder setProcessador(String processador) {
        this.computador.setProcessador(processador);
        return this;
    }

    public ComputadorBuilder setRam(String ram) {
        this.computador.setRam(ram);
        return this;
    }

    public ComputadorBuilder setArmazenamento(String armazenamento) {
        this.computador.setArmazenamento(armazenamento);
        return this;
    }

    public ComputadorBuilder setPlacaDeVideo(String placaDeVideo) {
        this.computador.setPlacaDeVideo(placaDeVideo);
        return this;
    }

    public ComputadorBuilder setSistemaOperacional(String sistemaOperacional) {
        this.computador.setSistemaOperacional(sistemaOperacional);
        return this;
    }

    public Computador build() {
        Computador computadorPronto = this.computador;
        this.reset();
        return computadorPronto;
    }
}
