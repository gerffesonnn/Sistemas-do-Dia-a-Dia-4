package Exercício_8_Sistema_de_Passagens_Aéreas;

public class ClasseEconomica extends Passagem {

    private boolean despacharMala;
    private double taxaBagagem;

    public ClasseEconomica(String nomePassageiro,
                           String numeroVoo,
                           double precoOriginal,
                           boolean despacharMala) {

        super(nomePassageiro, numeroVoo, precoOriginal);

        this.despacharMala = despacharMala;
        this.taxaBagagem = 120.00;
    }

    public boolean isDespacharMala() {
        return despacharMala;
    }

    public void setDespacharMala(boolean despacharMala) {
        this.despacharMala = despacharMala;
    }

    public double getTaxaBagagem() {
        return taxaBagagem;
    }

    public void setTaxaBagagem(double taxaBagagem) {
        this.taxaBagagem = taxaBagagem;
    }

    public double calcularPrecoFinal() {

        if (despacharMala) {
            return getPrecoOriginal() + taxaBagagem;
        }

        return getPrecoOriginal();
    }

    @Override
    public String toString() {

        return super.toString() +
                "\nClasse: Econômica" +
                "\nBagagem de Mão: Inclusa (10kg)" +
                "\nMala Despachada: " + (despacharMala ? "Sim" : "Não") +
                "\nPreço Final: R$ " +
                String.format("%.2f", calcularPrecoFinal());
    }
}