package locadora.model;
//Cobra o valor normal da diária multiplicado pela quantidade de dias.

public class EquipamentoSom extends Equipamento {
    private int potenciaWatts;
    private int quantidadeCanais;

    public EquipamentoSom(String codigo, String descricao, double valorDiaria, int potenciaWatts, int quantidadeCanais) {
        super(codigo, descricao, valorDiaria);
        this.potenciaWatts = potenciaWatts;
        this.quantidadeCanais = quantidadeCanais;
    }

    public int getPotenciaWatts() {
        return potenciaWatts;
    }

    public int getQuantidadeCanais() {
        return quantidadeCanais;
    }

    @Override
    public double calcularValorLocacao(int dias) {
        return getValorDiaria() * dias;
    }

    @Override
    public String toString() {
        return super.toString() + " | Som: " + potenciaWatts + "Watts " + quantidadeCanais + " canais";
    }
}