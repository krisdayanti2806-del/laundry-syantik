import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // pakai tampilan bawaan Java kalau gagal
        }
        UIManager.put("OptionPane.messageFont", view.Tema.FONT);
        UIManager.put("OptionPane.buttonFont", view.Tema.FONT);
        SwingUtilities.invokeLater(() -> new view.LoginForm().setVisible(true));
    }
}
