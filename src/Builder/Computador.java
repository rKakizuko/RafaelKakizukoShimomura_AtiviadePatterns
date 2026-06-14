package Builder;

public class Computador {
    private String processador = "N/A";
    private String ram = "N/A";
    private String armazenamento = "N/A";
    private String placaDeVideo = "N/A";
    private String sistemaOperacional = "N/A";

    public void setProcessador(String processador) { this.processador = processador; }
    public void setRam(String ram) { this.ram = ram; }
    public void setArmazenamento(String armazenamento) { this.armazenamento = armazenamento; }
    public void setPlacaDeVideo(String placaDeVideo) { this.placaDeVideo = placaDeVideo; }
    public void setSistemaOperacional(String sistemaOperacional) { this.sistemaOperacional = sistemaOperacional; }

    @Override
    public String toString() {
        return "Processador: " + processador + "\n" +
                "RAM: " + ram + "\n" +
                "Armazenamento: " + armazenamento + "\n" +
                "Placa de vídeo: " + placaDeVideo + "\n" +
                "Sistema operacional: " + sistemaOperacional;
    }
}
