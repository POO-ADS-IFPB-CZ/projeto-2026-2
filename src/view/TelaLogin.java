package view;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaLogin extends JDialog {
    private JPanel contentPane;
    private JTextField textField1;
    private JPasswordField passwordField1;
    private JButton entrarButton;
    private JButton criarContaButton;
    private JButton buttonOK;

    public TelaLogin() {
        setContentPane(contentPane);
        setTitle("Tela de Login");
        setBounds(0,0,400,400);
        setLocationRelativeTo(null);
        ImageIcon icon = new ImageIcon(
                "src/imgs/cadeado.png");
        setIconImage(icon.getImage());
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);
        entrarButton.addActionListener(e->{
            String email = textField1.getText();
            String senha = new String(
                    passwordField1.getPassword());
            System.out.println(email);
            System.out.println(senha);
        });
        criarContaButton.addActionListener(e ->{
            TelaCadastro telaCadastro = new TelaCadastro();
            telaCadastro.pack();
            telaCadastro.setVisible(true);
        });
    }

    public static void main(String[] args) {
        TelaLogin dialog = new TelaLogin();
//        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }

    private void createUIComponents() {
    }
}
