 package locadora.view;

 import locadora.controller.Locadora;
 import locadora.controller.LocadoraException;
 import locadora.model.Cliente;
 import locadora.model.Equipamento;
 import locadora.model.EquipamentoIluminacao;
 import locadora.model.EquipamentoProjecao;
 import locadora.model.EquipamentoSom;
 import locadora.model.Locacao;

 import javax.swing.JButton;
 import javax.swing.JFrame;
 import javax.swing.JOptionPane;
 import javax.swing.JPanel;
 import javax.swing.JScrollPane;
 import javax.swing.JTextArea;
 import java.awt.FlowLayout;

 public class MenuGUI extends JFrame {
    private Locadora locadora;
    private JTextArea areaTexto = new JTextArea(18, 55);

    public MenuGUI(Locadora locadora) {
        this.locadora = locadora;
        setTitle("Locadora de Equipamentos");
        setSize(680, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new FlowLayout());

        JButton b1 = new JButton("Cadastrar Equipamento");
        JButton b2 = new JButton("Cadastrar Cliente");
        JButton b3 = new JButton("Alugar");
        JButton b4 = new JButton("Devolver");
        JButton b5 = new JButton("Listar Equipamentos");
        JButton b6 = new JButton("Listar Clientes/Locações");

        b1.addActionListener(e -> cadastrarEquipamento());
        b2.addActionListener(e -> cadastrarCliente());
        b3.addActionListener(e -> alugar());
        b4.addActionListener(e -> devolver());
        b5.addActionListener(e -> listarEquipamentos());
        b6.addActionListener(e -> listarClientesELocacoes());

        painel.add(b1);
        painel.add(b2);
        painel.add(b3);
        painel.add(b4);
        painel.add(b5);
        painel.add(b6);

        areaTexto.setEditable(false);
        painel.add(new JScrollPane(areaTexto));
        add(painel);
    }

    private void cadastrarEquipamento() {
        try {
            String[] tipos = {"Som", "Iluminação", "Projeção"};
            int tipo = JOptionPane.showOptionDialog(
                    this, "Tipo:", "Equipamento",
                    0, JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]
            );
            if (tipo == -1) return;

            String codigo = JOptionPane.showInputDialog(this, "Código:");
            String desc = JOptionPane.showInputDialog(this, "Descrição:");
            double diaria = Double.parseDouble(JOptionPane.showInputDialog(this, "Diária:"));

            Equipamento eq = null;
            if (tipo == 0) {
                int watts = Integer.parseInt(JOptionPane.showInputDialog(this, "Potência (W):"));
                int canais = Integer.parseInt(JOptionPane.showInputDialog(this, "Canais:"));
                eq = new EquipamentoSom(codigo, desc, diaria, watts, canais);
            } else if (tipo == 1) {
                String estilo = JOptionPane.showInputDialog(this, "Tipo de iluminação:");
                int watts = Integer.parseInt(JOptionPane.showInputDialog(this, "Potência (W):"));
                eq = new EquipamentoIluminacao(codigo, desc, diaria, estilo, watts);
            } else {
                String res = JOptionPane.showInputDialog(this, "Resolução:");
                int lumens = Integer.parseInt(JOptionPane.showInputDialog(this, "Lúmens:"));
                eq = new EquipamentoProjecao(codigo, desc, diaria, res, lumens);
            }

            locadora.cadastrarEquipamento(eq);
            JOptionPane.showMessageDialog(this, "Equipamento cadastrado!");
            listarEquipamentos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void cadastrarCliente() {
        try {
            String nome = JOptionPane.showInputDialog(this, "Nome:");
            String cpf = JOptionPane.showInputDialog(this, "CPF:");
            String tel = JOptionPane.showInputDialog(this, "Telefone:");

            locadora.cadastrarCliente(new Cliente(nome, cpf, tel));
            JOptionPane.showMessageDialog(this, "Cliente cadastrado!");
            listarClientesELocacoes();
        } catch (LocadoraException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void alugar() {
        try {
            String cpf = JOptionPane.showInputDialog(this, "CPF do cliente:");
            String codigo = JOptionPane.showInputDialog(this, "Código do equipamento:");
            int dias = Integer.parseInt(JOptionPane.showInputDialog(this, "Dias:"));

            Locacao loc = locadora.alugarEquipamento(cpf, codigo, dias);
            JOptionPane.showMessageDialog(this, "Locado!\n" + loc);
            listarClientesELocacoes();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void devolver() {
        try {
            int num = Integer.parseInt(JOptionPane.showInputDialog(this, "Número da locação:"));
            locadora.devolverEquipamento(num);
            JOptionPane.showMessageDialog(this, "Devolvido!");
            listarClientesELocacoes();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void listarEquipamentos() {
        String s = "--- EQUIPAMENTOS ---\n";
        for (Equipamento eq : locadora.getEquipamentos()) {
            s += eq + "\n";
        }
        areaTexto.setText(s);
    }

    private void listarClientesELocacoes() {
        String s = "--- CLIENTES ---\n";
        for (Cliente c : locadora.getClientes()) {
            s += c + "\n";
        }
        s += "\n--- LOCAÇÕES ---\n";
        for (Locacao l : locadora.getLocacoes()) {
            s += l + "\n";
        }
        areaTexto.setText(s);
    }
}
