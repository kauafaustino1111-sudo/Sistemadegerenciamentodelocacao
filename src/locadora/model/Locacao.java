package locadora.model;
//Conecta um Cliente a um Equipamento por uma quantidade de dias.
//Calcula o valor total usando polimofismo.

public class Locacao {
    private int numero;
    private Cliente cliente;
    private Equipamento equipamento;
    private int dias;
    private double valorTotal;
    private boolean ativa;

    public Locacao(int numero, Cliente cliente, Equipamento equipamento, int dias) {
        this.numero = numero;
        this.cliente = cliente;
        this.equipamento = equipamento;
        this.dias = dias;
        this.valorTotal = equipamento.calcularValorLocacao(dias);
        this.ativa = true;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Equipamento getEquipamento() {
        return equipamento;
    }

    public int getDias() {
        return dias;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void finalizar() {
        this.ativa = false;
    }

    @Override
    public String toString() {
        String status = "Ativa";
        if (!ativa) {
            status = "Finalizada";
        }
        return "Locação #" + numero + " | Cliente: " + cliente.getNome() +
                " | Equipamento: " + equipamento.getDescricao() +
                " | Dias: " + dias + " | Total: R$ " + valorTotal + " | " + status;
    }
}
