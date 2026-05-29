package app;

import java.awt.*;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.print.attribute.standard.JobKOctets;
import javax.swing.*;
import java.awt.image.BufferedImage;
public class SignUpPanel extends JPanel {
BufferedImage backgroundImage;
BufferedImage logo;
JLabel enterAccountName;
JLabel enterPassword;
JTextArea accountName;
JTextArea password;
JButton confirm;
JButton login;


public SignUpPanel(JFrame frame){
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
    
    setLayout(null); 
    PasswordHelper passwordHelper = new PasswordHelper();
    login  = new JButton("Sign in");
    login.setForeground(Color.WHITE);
    login.setFont(new Font("Arial", Font.BOLD, 16));
    accountName = new JTextArea();
    password = new JTextArea();
    confirm = new JButton("Confirm");
    enterAccountName = new JLabel("Username");
    enterPassword = new JLabel("Password");
    enterAccountName.setForeground(Color.WHITE);
    enterAccountName.setFont(new Font("Arial", Font.BOLD, 16));
    enterPassword.setForeground(Color.WHITE);
    enterPassword.setFont(new Font("Arial", Font.BOLD, 16));
    enterAccountName.setBounds(910, 350, 120, 80);
    enterPassword.setBounds(910, 450, 120, 80 );



    JScrollPane accountScroll = new JScrollPane(accountName);
    JScrollPane passwordScroll = new JScrollPane(password);
    accountScroll.setBounds(900, 400, 100, 50);
    passwordScroll.setBounds(900, 500, 100, 50);
    confirm.setBounds(900, 700, 120, 40);
    login.setBounds(1700, 20, 200, 60);

    this.add(accountScroll);
    this.add(passwordScroll);
    this.add(confirm);
    this.add(enterAccountName);
    this.add(enterPassword);
    this.add(login);

    confirm.addActionListener(e->{
    String usernameEntered = accountName.getText();
    String passwordEntered = password.getText();
    if (!passwordHelper.checkForDuplicatedUsername(usernameEntered)){
        passwordHelper.createAccount(usernameEntered, passwordEntered);
        frame.setContentPane(new PromptLangPanel(DatabaseManager.getUser_Id(usernameEntered), frame)); // make return id via credential object
        frame.revalidate();
        frame.repaint();

    }
    else {
        JLabel accountExists = new JLabel("Username is taken");
        accountExists.setForeground(Color.WHITE);
        accountExists.setFont(new Font("Arial", Font.BOLD, 16));
        accountExists.setBounds(890, 620, 250, 40);
        this.add(accountExists);
        this.revalidate(); //this is referring to the panel, not frame, either works though
        this.repaint();
    }

    
    
    // continue to check if exists within database otherwise make!
    });

    login.addActionListener(e->{
        frame.setContentPane(new LoginPanel(frame));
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
