package locadora.model;
//Aplica 10% de desconto quando o aluguel for de 5 dias ou mais.

public class EquipamentoProjecao extends Equipamento {
    private String resolucao;
    private int luminosidadeLumens;

    public EquipamentoProjecao(String codigo, String descricao, double valorDiaria, String resolucao, int luminosidadeLumens) {
        super(codigo, descricao, valorDiaria);
        this.resolucao = resolucao;
        this.luminosidadeLumens = luminosidadeLumens;
    }

    public String getResolucao() {
        return resolucao;
    }

    public int getLuminosidadeLumens() {
        return luminosidadeLumens;
    }

    @Override
    public double calcularValorLocacao(int dias) {
        double total = getValorDiaria() * dias;
        if (dias >= 5) {
            total = total - (total * 0.10);
        }
        return total;
    }

    @Override
    public String toString() {
        return super.toString() + " | Projeção: " + resolucao + ", " + luminosidadeLumens + " lúmens";
    }
}