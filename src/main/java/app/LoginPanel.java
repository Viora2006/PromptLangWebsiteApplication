package app;
import java.awt.*;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.print.attribute.standard.PageRanges;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.image.BufferedImage;
import javax.swing.JFrame;


public class LoginPanel extends JPanel {
   JTextArea accountInput;
   JTextArea passwordInput;
   JButton login;
   JButton signUp;
   boolean loginSuccessful;
   BufferedImage backgroundImage;
   JFrame frame;

   public LoginPanel(JFrame frame){
    setLayout(null);
     try {
            // loads image from resources folder
            backgroundImage = ImageIO.read(
                getClass().getResource("/purpleishBackground.png")
            );
        } 
        catch (IOException e) {
            e.printStackTrace();
        }
        this.frame = frame;

        this.accountInput = new JTextArea();
        this.passwordInput = new JTextArea();
        this.login = new JButton("Login");
        this.signUp = new JButton("Sign up");

        JScrollPane JScrollAcc = new JScrollPane(accountInput);
        JScrollPane JScrollPass = new JScrollPane(passwordInput);
        JScrollAcc.setBounds(900, 400, 100, 50);
        JScrollPass.setBounds(900, 500, 100, 50);
        
        login.setBounds(900, 600, 120, 40);
        signUp.setBounds(900, 700, 120,40  );

        this.add(JScrollAcc);
        this.add(JScrollPass);
        this.add(login);
        this.add(signUp);
        PasswordHelper passwordHelper = new PasswordHelper();

    

        login.addActionListener(e-> {
            String username = accountInput.getText();
            String password = passwordInput.getText();
            Credentials credentials =  passwordHelper.verifyUser(username, password);
            if (credentials.getLoginValid()){
                frame.setContentPane(new PromptLangPanel(credentials.getUser_id()));
                frame.revalidate();
                frame.repaint();

              }
         });

         signUp.addActionListener(e2-> {
            frame.setContentPane(new SignUpPanel(frame));
            frame.revalidate();
            frame.repaint();
            
         });





   


   }

       @Override
        protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // draw image stretched to panel size
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
    }


   


}
