import desafio2.Pessoa;

import javax.swing.*;

void main() {
    JFrame janela = new JFrame("Exemplo Swing");
    janela.setSize(300, 500);
    janela.setLayout(null);

    JButton button = new JButton("Cadastrar");
    button.setBounds(20, 380, 150, 40);

    JButton button2 = new JButton("Mostrar Lista");
    button2.setBounds(20, 330, 150, 40);

    JLabel label = new JLabel("Nome");
    label.setBounds(20, 50, 150, 40);

    JTextField input = new JTextField();
    input.setBounds(20, 80, 150, 40);

    JLabel label2 = new JLabel("E-mail");
    label2.setBounds(20, 130, 150, 40);

    JTextField input1 = new JTextField();
    input1.setBounds(20, 160, 150, 40);

    JLabel label3 = new JLabel("Telefone");
    label3.setBounds(20, 210, 150, 40);


    JTextField input2 = new JTextField();
    input2.setBounds(20, 240, 150, 40);

    janela.add(button);
    janela.add(button2);
    janela.add(input);
    janela.add(input1);
    janela.add(input2);
    janela.add(label);
    janela.add(label2);
    janela.add(label3);

    button.addActionListener(e -> {
        String nome = input.getText();
        String email = input1.getText();
        String telefone = input2.getText();

        JOptionPane.showMessageDialog(null, "Dados Salvos com sucesso! " + "\n" + nome + "\n" + email + "\n" + telefone);

    });


    button2.addActionListener(e -> {
        
    })

    ArrayList <Pessoa> lista = new ArrayList<>

    janela.setVisible(true);


}