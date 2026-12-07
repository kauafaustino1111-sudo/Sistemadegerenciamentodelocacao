package locadora.model;
//Cobra um acréscimo de 10% sobre o valor total da locação.

public class EquipamentoIluminacao extends Equipamento {
    private String tipo;
    private int potenciaWatts;

    public EquipamentoIluminacao(String codigo, String descricao, double valorDiaria, String tipo, int potenciaWatts) {
        super(codigo, descricao, valorDiaria);
        this.tipo = tipo;
        this.potenciaWatts = potenciaWatts;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPotenciaWatts() {
        return potenciaWatts;
    }

    @Override
    public double calcularValorLocacao(int dias) {
        double total = getValorDiaria() * dias;
        return total + (total * 0.10);
    }

    @Override
    public String toString() {
        return super.toString() + " | Iluminação: " + tipo + ", " + potenciaWatts + "W";
    }
}
