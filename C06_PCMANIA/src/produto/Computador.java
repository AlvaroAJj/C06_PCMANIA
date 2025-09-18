package produto;

public class Computador {
    private String marca;
    private float preco;
    private HardwareBasico processador;
    private HardwareBasico memoriaRam;
    private HardwareBasico hd;
    private SistemaOperacional so;
    private MemoriaUSB acessorio;

    public Computador(String marca, float preco,
                      HardwareBasico processador,
                      HardwareBasico memoriaRam,
                      HardwareBasico hd,
                      SistemaOperacional so,
                      MemoriaUSB acessorio) {
        this.marca = marca;
        this.preco = preco;
        this.processador = processador;
        this.memoriaRam = memoriaRam;
        this.hd = hd;
        this.so = so;
        this.acessorio = acessorio;
    }

    public float getPreco() { return preco; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Marca: ").append(marca).append("\n");
        sb.append("  Preço: R$").append(String.format("%.2f", preco)).append("\n");
        sb.append("  Processador: ").append(processador).append("\n");
        sb.append("  Memória RAM: ").append(memoriaRam).append("\n");
        sb.append("  HD: ").append(hd).append("\n");
        sb.append("  Sistema Operacional: ").append(so).append("\n");
        sb.append("  Acessório: ").append(acessorio).append("\n");
        return sb.toString();
    }
}
