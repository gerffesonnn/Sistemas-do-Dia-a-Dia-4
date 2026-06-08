package Exercício_7_Sistema_de_Contas_de_Usuário;

public class ContaStreaming {

    private String nomeUsuario;
    private String email;
    private double precoBase;
    private TipoPlano tipoPlano;

    public ContaStreaming(String nomeUsuario, String email, TipoPlano tipoPlano) {
        this.nomeUsuario = nomeUsuario;
        this.email = email;
        this.tipoPlano = tipoPlano;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    public TipoPlano getTipoPlano() {
        return tipoPlano;
    }

    public void setTipoPlano(TipoPlano tipoPlano) {
        this.tipoPlano = tipoPlano;
    }

    @Override
    public String toString() {
        return "Nome: " + nomeUsuario +
                "\nEmail: " + email +
                "\nPlano: " + tipoPlano +
                "\nPreço: R$ " + String.format("%.2f", precoBase);
    }
}