package pds;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import net.miginfocom.swing.MigLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class atv3pds extends JFrame {

    private JPanel contentPane;
    private JTextField txtNome;
    private JTextField txtTelefone;
    private JLabel lblResultado;

    private ButtonGroup grupoPlano = new ButtonGroup();
    private ButtonGroup grupoDuracao = new ButtonGroup();
    private ButtonGroup grupoFrequencia = new ButtonGroup();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                atv3pds frame = new atv3pds();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public atv3pds() {
        setTitle("Academia Treino Fit");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 380);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new MigLayout("", "[grow][grow][grow][grow]", "[][][][][][][][][][]"));
        setContentPane(contentPane);

        JLabel titulo = new JLabel("CADASTRO DE CLIENTE - ACADEMIA TREINO FIT");
        contentPane.add(titulo, "cell 0 0 4 1,alignx center");

        contentPane.add(new JLabel("Nome:"), "cell 0 1");
        txtNome = new JTextField();
        contentPane.add(txtNome, "cell 1 1 3 1,growx");

        contentPane.add(new JLabel("Telefone:"), "cell 0 2");
        txtTelefone = new JTextField();
        contentPane.add(txtTelefone, "cell 1 2 3 1,growx");

     
        contentPane.add(new JLabel("Tipo de Plano:"), "cell 0 3");

        JRadioButton rbBasico = new JRadioButton("Basico");
        JRadioButton rbInter = new JRadioButton("Intermediario");
        JRadioButton rbPremium = new JRadioButton("Premium");

        grupoPlano.add(rbBasico);
        grupoPlano.add(rbInter);
        grupoPlano.add(rbPremium);

        contentPane.add(rbBasico, "cell 1 3");
        contentPane.add(rbInter, "cell 2 3");
        contentPane.add(rbPremium, "cell 3 3");

    
        contentPane.add(new JLabel("Duração:"), "cell 0 4");

        JRadioButton rbMensal = new JRadioButton("Mensal");
        JRadioButton rbSemestral = new JRadioButton("Semestral");
        JRadioButton rbAnual = new JRadioButton("Anual");

        grupoDuracao.add(rbMensal);
        grupoDuracao.add(rbSemestral);
        grupoDuracao.add(rbAnual);

        contentPane.add(rbMensal, "cell 1 4");
        contentPane.add(rbSemestral, "cell 2 4");
        contentPane.add(rbAnual, "cell 3 4");

    
        contentPane.add(new JLabel("Frequência:"), "cell 0 5");

        JRadioButton rb2x = new JRadioButton("2x");
        JRadioButton rb3x = new JRadioButton("3x");
        JRadioButton rb5x = new JRadioButton("5x");

        grupoFrequencia.add(rb2x);
        grupoFrequencia.add(rb3x);
        grupoFrequencia.add(rb5x);

        contentPane.add(rb2x, "cell 1 5");
        contentPane.add(rb3x, "cell 2 5");
        contentPane.add(rb5x, "cell 3 5");

 
        JButton btnCalcular = new JButton("Calcular");
        contentPane.add(btnCalcular, "cell 1 7");

        lblResultado = new JLabel("Valor final: ");
        contentPane.add(lblResultado, "cell 2 7");

      
        btnCalcular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

         
                if (txtNome.getText().isEmpty() || txtTelefone.getText().isEmpty()
                        || grupoPlano.getSelection() == null
                        || grupoDuracao.getSelection() == null
                        || grupoFrequencia.getSelection() == null) {

                    JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
                    return;
                }

      
                String plano = "";
                if (rbBasico.isSelected()) plano = "Basico";
                if (rbInter.isSelected()) plano = "Intermediario";
                if (rbPremium.isSelected()) plano = "Premium";

                String duracao = "";
                if (rbMensal.isSelected()) duracao = "Mensal";
                if (rbSemestral.isSelected()) duracao = "Semestral";
                if (rbAnual.isSelected()) duracao = "Anual";

                String freq = "";
                if (rb2x.isSelected()) freq = "2x";
                if (rb3x.isSelected()) freq = "3x";
                if (rb5x.isSelected()) freq = "5x";

                double valor = Calculadora.calcular(plano, duracao, freq);

      
                lblResultado.setText("Valor final: R$ " + String.format("%.2f", valor));
            }
        });
    }
}