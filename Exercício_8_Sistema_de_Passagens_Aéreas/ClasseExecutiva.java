package Exercício_8_Sistema_de_Passagens_Aéreas;

public class ClasseExecutiva extends Passagem {

    private boolean servicoBordoVip;
    private boolean acessoSalaVip;

    public ClasseExecutiva(String nomePassageiro,
                           String numeroVoo,
                           double precoOriginal) {

        super(nomePassageiro, numeroVoo, precoOriginal);

        this.servicoBordoVip = true;
        this.acessoSalaVip = true;
    }

    public boolean isServicoBordoVip() {
        return servicoBordoVip;
    }

    public void setServicoBordoVip(boolean servicoBordoVip) {
        this.servicoBordoVip = servicoBordoVip;
    }

    public boolean isAcessoSalaVip() {
        return acessoSalaVip;
    }

    public void setAcessoSalaVip(boolean acessoSalaVip) {
        this.acessoSalaVip = acessoSalaVip;
    }

    public double calcularPrecoFinal() {
        return getPrecoOriginal() * 1.5;
    }

    @Override
    public String toString() {

        return super.toString() +
                "\nClasse: Executiva" +
                "\nMalas Gratuitas: 2 (até 23kg)" +
                "\nServiço de Bordo VIP: " +
                (servicoBordoVip ? "Ativo" : "Inativo") +
                "\nAcesso Sala VIP: " +
                (acessoSalaVip ? "Sim" : "Não") +
                "\nPreço Final: R$ " +
                String.format("%.2f", calcularPrecoFinal());
    }
}
