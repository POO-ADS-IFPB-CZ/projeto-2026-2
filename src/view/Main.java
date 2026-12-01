import javax.swing.*;

void main(){

    ImageIcon icon = new ImageIcon("ok.png");
    String perfis[] = {"Aluno", "Professor", "Gestor"};
    int retorno = JOptionPane.showOptionDialog(
            null,
            "Escolha seu perfil",
            "Entrada de dados",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            icon,
            perfis,
            perfis[0]);
    System.out.println(retorno);

}