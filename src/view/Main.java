import service.PessoaService;

import javax.swing.*;

void main(){

    JFileChooser chooser = new JFileChooser();
    chooser.setDialogTitle("Escolha uma pasta");
    chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
    chooser.showDialog(null, "OK");

    PessoaService service = null;

    try{
        service =
                new PessoaService(chooser.getSelectedFile());
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null,
                "Falha ao abrir arquivo");
    }

    while (true){
        String opcoes[] = {"Cadastrar", "Listar", "Sair"};
        switch (JOptionPane.showOptionDialog(null,
                "Escolha a opção",
                "Menu",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcoes,
                opcoes[0]
                )){
            case 0 -> System.out.println("Cadstrar");
            //TODO: Fazer...
            case 1 -> {
                try {
                    JOptionPane.showMessageDialog(null,
                            service.listar());
                } catch (IOException | ClassNotFoundException e) {
                    JOptionPane.showMessageDialog(null,
                            "Falha ao ler arquivo");
                }
            }
            case 2 -> System.exit(0);
            default -> System.exit(0);
        }
    }

}