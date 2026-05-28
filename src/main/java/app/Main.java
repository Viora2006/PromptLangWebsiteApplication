package app;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args){
        JFrame frame = new JFrame();
        frame.setTitle("PromptLang");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new LoginPanel(frame));
         frame.setVisible(true);
    }
}