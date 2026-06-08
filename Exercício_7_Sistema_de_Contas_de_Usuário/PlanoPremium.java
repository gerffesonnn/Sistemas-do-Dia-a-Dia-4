package Exercício_7_Sistema_de_Contas_de_Usuário;

public class PlanoPremium extends ContaStreaming {

    private String qualidadeVideo;
    private int limiteTelas;
    private boolean permiteDownload;

    public PlanoPremium(String nomeUsuario, String email) {
        super(nomeUsuario, email, TipoPlano.PREMIUM);

        setPrecoBase(50.0);

        this.qualidadeVideo = "4K Ultra HD";
        this.limiteTelas = 4;
        this.permiteDownload = true;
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

    public boolean isPermiteDownload() {
        return permiteDownload;
    }

    public void setPermiteDownload(boolean permiteDownload) {
        this.permiteDownload = permiteDownload;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nQualidade: " + qualidadeVideo +
                "\nTelas Simultâneas: " + limiteTelas +
                "\nDownload Offline: " +
                (permiteDownload ? "Sim" : "Não");
    }
}
