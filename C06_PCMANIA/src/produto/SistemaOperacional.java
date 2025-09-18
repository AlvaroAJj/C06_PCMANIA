package produto;

public class SistemaOperacional {
    private String nome;
    private int bits;

    public SistemaOperacional(String nome, int bits) {
        this.nome = nome;
        this.bits = bits;
    }

    public String getNome() { return nome; }
    public int getBits() { return bits; }

    @Override
    public String toString() {
        return nome + " " + bits + "(bits)";
    }
}
