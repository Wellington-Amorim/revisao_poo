import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String nome;
    private String endereco;
    private List<Quarto> quartos;

    public Hotel(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.quartos = new ArrayList<>();
    }

    public void adicionarQuarto(Quarto quarto) {
        quartos.add(quarto);
    }
    public void hospedar(Hospede hospede, int numeroQuarto) {
        for (Quarto q : quartos) {
            if (q.getNumero() == numeroQuarto) {
                q.ocupar(hospede);
                return;
            }
        }
        System.out.println("Quarto não encontrado!");
        System.out.println("-----------------------------");
    }
    public void realizarCheckout(int numeroQuarto) {
        for (Quarto q : quartos) {
            if (q.getNumero() == numeroQuarto) {
                q.liberar();
                return;
            }
        }
        System.out.println("Quarto não encontrado!");
        System.out.println("-----------------------------");
    }
    public void exibirRelatorioOcupacao() {
        System.out.println("Relatório de ocupação do Hotel " + nome + ":");
        for (Quarto q : quartos) {
            String status = q.isOcupado() ? "Ocupado por " + q.getHospedeAtual().getNome() : "Disponível";
            System.out.println("Quarto " + q.getNumero() + " (" + q.getTipo() + "): " + status);
        }
        System.out.println("-----------------------------");
    }
}
