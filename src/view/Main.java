import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

void main(){

    JFileChooser chooser = new JFileChooser();
    chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
    chooser.setMultiSelectionEnabled(true);
    FileNameExtensionFilter filtro =
            new FileNameExtensionFilter(
                    "Imagens",
                    "png", "jpg", "svg");
    chooser.setFileFilter(filtro);
    chooser.setDialogTitle("Escolha um arquivo");
    chooser.showDialog(null, "OK");

    File file = chooser.getSelectedFile();
    System.out.println(file.getPath());

}