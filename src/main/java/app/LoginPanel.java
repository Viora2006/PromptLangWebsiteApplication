package app;
import java.awt.*;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.print.attribute.standard.PageRanges;

import java.awt.image.BufferedImage;

import javax.swing.*;


public class LoginPanel extends JPanel {
   JTextArea accountInput;
   JTextArea passwordInput;
   JButton login;
   JButton signUp;
   boolean loginSuccessful;
   BufferedImage backgroundImage;
   BufferedImage logo;
   JFrame frame;
   JLabel usernameLabel;
   JLabel passwordLabel;
   

   public LoginPanel(JFrame frame){
    setLayout(null);
     try {
            // loads image from resources folder
            backgroundImage = ImageIO.read(
                getClass().getResource("/purpleishBackground.png")
            
            );
            logo = ImageIO.read(
                getClass().getResource("/LogoPromptLang.png")
            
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
        usernameLabel = new JLabel("Username");
        passwordLabel = new JLabel("Password");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        usernameLabel.setForeground(Color.WHITE);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 16));
        passwordLabel.setForeground(Color.WHITE);

        usernameLabel.setBounds(910, 350, 120, 80 );
        passwordLabel.setBounds(910, 450, 120, 80);

        JScrollPane JScrollAcc = new JScrollPane(accountInput);
        JScrollPane JScrollPass = new JScrollPane(passwordInput);
        JScrollAcc.setBounds(900, 400, 100, 50);
        JScrollPass.setBounds(900, 500, 100, 50);
        
        login.setBounds(900, 600, 100, 40);
        signUp.setBounds(900, 700, 100,40  );

        this.add(JScrollAcc);
        this.add(JScrollPass);
        this.add(login);
        this.add(signUp);
        this.add(usernameLabel);
        this.add(passwordLabel);
        PasswordHelper passwordHelper = new PasswordHelper();

    

        login.addActionListener(e-> {
            String username = accountInput.getText();
            String password = passwordInput.getText();
            Credentials credentials =  passwordHelper.verifyUser(username, password);
            if (credentials.getLoginValid()){
                frame.setContentPane(new PromptLangPanel(credentials.getUser_id(), frame));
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
        g.drawImage(logo,600, -60, 700, 500, null);
    }


   


}
