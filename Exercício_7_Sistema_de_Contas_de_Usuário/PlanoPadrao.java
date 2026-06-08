package Exercício_7_Sistema_de_Contas_de_Usuário;

public class PlanoPadrao extends ContaStreaming {

    private String qualidadeVideo;
    private int limiteTelas;

    public PlanoPadrao(String nomeUsuario, String email) {
        super(nomeUsuario, email, TipoPlano.PADRAO);

        setPrecoBase(30.0);

        this.qualidadeVideo = "Full HD";
        this.limiteTelas = 2;
    }

    public String getQualidadeVideo() {
        return qualidadeVideo;
    }

    public void setQualidadeVideo(String qualidadeVideo) {
        this.qualidadeVideo = qualidadeVideo;
    }

    public int getLimiteTelas() {
        return limiteTelas;
    }

    public void setLimiteTelas(int limiteTelas) {
        this.limiteTelas = limiteTelas;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nQualidade: " + qualidadeVideo +
                "\nTelas Simultâneas: " + limiteTelas;
    }
}