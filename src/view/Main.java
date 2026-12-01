import javax.swing.*;

void main(){

    ImageIcon icon = new ImageIcon("ok.png");
    switch (JOptionPane.showConfirmDialog(null,
            "Deseja continuar?", "Pergunta",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.WARNING_MESSAGE,
            icon)){
        case JOptionPane.YES_OPTION ->
                System.out.println("apertou sim");
        case JOptionPane.NO_OPTION ->
                System.out.println("apertou não");
        case JOptionPane.CANCEL_OPTION ->
                System.out.println("cancelou");
        case JOptionPane.CLOSED_OPTION ->
                System.out.println("fechou");
    }

}