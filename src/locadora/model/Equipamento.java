package locadora.model;

public abstract class Equipamento {
    private String codigo;
    private String descricao;
    private double valorDiaria;
    private boolean disponivel;

    public Equipamento(String codigo, String descricao, double valorDiaria) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.valorDiaria = valorDiaria;
        this.disponivel = true;
    }

    public abstract double calcularValorLocacao(int dias);

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        String status = "Disponível";
        if (!disponivel) {
            status = "Alugado";
        }
        return codigo + " - " + descricao + " | Diária: R$ " + valorDiaria + " | " + status;
    }
}