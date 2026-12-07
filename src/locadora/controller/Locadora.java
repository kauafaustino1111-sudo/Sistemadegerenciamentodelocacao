package locadora.controller;
//Guarda as 3 listas (ArrayList) em mem´moria e fas operações usando sos comandos for e if/else;
//Cadastrar equipamentos e cliente(bloqueando códigos/CPFs duplicados);
//Buscar equipamento por código e cliente por CPF;
//Realizar a locação (valida se existem, se o eequipamento está disponível e marca como alufgado);
//Listar equipamentos, clientes e locações;


 import locadora.model.Cliente;
 import locadora.model.Equipamento;
 import locadora.model.Locacao;
 import java.util.ArrayList;

 public class Locadora {
    private ArrayList<Equipamento> equipamentos = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private ArrayList<Locacao> locacoes = new ArrayList<>();
    private int proximoNumero = 1;

    public void cadastrarEquipamento(Equipamento eq) throws LocadoraException {
        if (buscarEquipamento(eq.getCodigo()) != null) {
            throw new LocadoraException("Código já cadastrado.");
        }
        equipamentos.add(eq);
    }

    public void cadastrarCliente(Cliente cli) throws LocadoraException {
        if (buscarCliente(cli.getCpf()) != null) {
            throw new LocadoraException("CPF já cadastrado.");
        }
        clientes.add(cli);
    }

    public Equipamento buscarEquipamento(String codigo) {
        for (Equipamento eq : equipamentos) {
            if (eq.getCodigo().equalsIgnoreCase(codigo)) {
                return eq;
            }
        }
        return null;
    }

    public Cliente buscarCliente(String cpf) {
        for (Cliente cli : clientes) {
            if (cli.getCpf().equals(cpf)) {
                return cli;
            }
        }
        return null;
    }

    public Locacao alugarEquipamento(String cpf, String codigo, int dias) throws LocadoraException {
        Cliente cli = buscarCliente(cpf);
        Equipamento eq = buscarEquipamento(codigo);

        if (cli == null) throw new LocadoraException("Cliente não encontrado.");
        if (eq == null) throw new LocadoraException("Equipamento não encontrado.");
        if (!eq.isDisponivel()) throw new LocadoraException("Equipamento indisponível.");
        if (dias <= 0) throw new LocadoraException("Dias deve ser maior que zero.");

        eq.setDisponivel(false);
        Locacao loc = new Locacao(proximoNumero++, cli, eq, dias);
        locacoes.add(loc);
        return loc;
    }

    public void devolverEquipamento(int numero) throws LocadoraException {
        for (Locacao loc : locacoes) {
            if (loc.getNumero() == numero) {
                if (!loc.isAtiva()) throw new LocadoraException("Locação já finalizada.");
                loc.finalizar();
                loc.getEquipamento().setDisponivel(true);
                return;
            }
        }
        throw new LocadoraException("Locação não encontrada.");
    }

    public ArrayList<Equipamento> getEquipamentos() {
        return equipamentos;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Locacao> getLocacoes() {
        return locacoes;
    }
}
