public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel("Quero Dormir Bem", "Rua Está Tarde, 123");

        Quarto quarto1 = new Quarto(101, "Simples", 100.0);
        Quarto quarto2 = new Quarto(102, "Duplo", 150.0);
        Quarto quarto3 = new Quarto(103, "Suite", 300.0);
        hotel.adicionarQuarto(quarto1);
        hotel.adicionarQuarto(quarto2);
        hotel.adicionarQuarto(quarto3);

        Hospede hospede1 = new Hospede("João de Souza", "123.456.789-00");
        Hospede hospede2 = new Hospede("Maria da Silva", "987.654.321-00");

        hotel.exibirRelatorioOcupacao();

        hotel.hospedar(hospede1, 101);
        hotel.hospedar(hospede2, 101);
        hotel.hospedar(hospede2, 103);

        hotel.exibirRelatorioOcupacao();

        hotel.realizarCheckout(101);

        hotel.exibirRelatorioOcupacao();
    }
}


