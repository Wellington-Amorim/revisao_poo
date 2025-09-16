public class Quarto {
    private int numero;
    private String tipo;
    private double precoPorNoite;
    private boolean ocupado;
    private Hospede hospedeAtual;

    public Quarto(int numero, String tipo, double precoPorNoite) {
        this.numero = numero;
        this.tipo = tipo;
        this.precoPorNoite = precoPorNoite;
        this.ocupado = false;
        this.hospedeAtual = null;
    };

    public void ocupar(Hospede hospede) {
        if (!ocupado) {
            this.hospedeAtual = hospede;
            this.ocupado = true;
            System.out.println("Feita a hospedagem!");
        } else {
            System.out.println("Quarto já está ocupado!");
        }
        System.out.println("-----------------------------");
    }
    public void liberar() {
        this.hospedeAtual = null;
        this.ocupado = false;
        System.out.println("Checkout realizado!");
        System.out.println("-----------------------------");
    }
    public int getNumero() {
        return numero;
    }
    public boolean isOcupado() {
        return ocupado;
    }
    public Hospede getHospedeAtual() {
        return hospedeAtual;
    }
    public String getTipo() {
        return tipo;
    }
}
