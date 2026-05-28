package app;

import java.awt.*;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.print.attribute.standard.JobKOctets;
import javax.swing.*;
import java.awt.image.BufferedImage;
public class SignUpPanel extends JPanel {
BufferedImage backgroundImage;
JTextArea accountName;
JTextArea password;
JButton confirm;


public SignUpPanel(JFrame frame){
      try {
            // loads image from resources folder
            backgroundImage = ImageIO.read(
                getClass().getResource("/purpleishBackground.png")
            );
        } 
        catch (IOException e) {
            e.printStackTrace();
        }
    
    setLayout(null); 
    PasswordHelper passwordHelper = new PasswordHelper();
    accountName = new JTextArea();
    password = new JTextArea();
    confirm = new JButton("Confirm");


    JScrollPane accountScroll = new JScrollPane(accountName);
    JScrollPane passwordScroll = new JScrollPane(password);
    accountScroll.setBounds(900, 400, 100, 50);
    passwordScroll.setBounds(900, 500, 100, 50);
    confirm.setBounds(900, 600, 120, 40);

    this.add(accountScroll);
    this.add(passwordScroll);
    this.add(confirm);

    confirm.addActionListener(e->{
    String usernameEntered = accountName.getText();
    String passwordEntered = password.getText();
    if (!passwordHelper.checkForDuplicatedUsername(usernameEntered)){
        passwordHelper.createAccount(usernameEntered, passwordEntered);
        frame.setContentPane(new PromptLangPanel(DatabaseManager.getUser_Id(usernameEntered))); // make return id via credential object
        frame.revalidate();
        frame.repaint();

    }
    else {
        JLabel accountExists = new JLabel("Username is taken");
        accountExists.setForeground(Color.WHITE);
        accountExists.setFont(new Font("Arial", Font.BOLD, 16));
        accountExists.setBounds(900, 700, 250, 40);
        this.add(accountExists);
        this.revalidate(); //this is referring to the panel, not frame, either works though
        this.repaint();
    }

    
    
    // continue to check if exists within database otherwise make!
    });
    
   


    
    
}
    
    
    
    
    
    
    
    
    @Override
        protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // draw image stretched to panel size
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
    }
}
