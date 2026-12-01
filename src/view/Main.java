import javax.swing.*;

void main(){

    ImageIcon icon = new ImageIcon("ok.png");
    JOptionPane.showMessageDialog(null,
            "Salvo com sucesso",
            "Confirmação",
            JOptionPane.INFORMATION_MESSAGE,
            icon);

}