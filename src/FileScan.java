import java.io.File;
import javax.swing.*;


public class FileScan {
    private static String filePath;

    public static void main(String[] args) {
        String file = null;
        JFileChooser chooser = new JFileChooser();


        if (args.length > 0) filePath = args[0];
        else {

            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select File to Scan");
            int userSelection = fileChooser.showOpenDialog(null);

            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                filePath = selectedFile.getAbsolutePath();
            } else {
                System.out.println("existing file selected. Exiting.");
                return; //
            }
        }

        if (filePath != null) {
            System.out.println("Processing file: " + filePath);

       
        }
    }
}