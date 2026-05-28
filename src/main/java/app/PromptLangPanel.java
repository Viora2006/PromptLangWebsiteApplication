package app;

import java.awt.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.imageio.ImageIO;
import javax.print.attribute.standard.JobKOctets;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;



public class PromptLangPanel extends JPanel{
  
   
    JTextArea promptInput;
    JButton generateButton;
    JTextArea codeOutput;
    BufferedImage backgroundImage;
    JButton signout;
    int user_id;
    


    public PromptLangPanel(int user_id, JFrame frame){
        this.user_id = user_id;
    try {
            // loads image from resources folder
            backgroundImage = ImageIO.read(
                getClass().getResource("/purpleishBackground.png")
            );
        } 
        catch (IOException e) {
            e.printStackTrace();
        }
       

    
       
        this.setBackground(Color.DARK_GRAY);
        setLayout(null); // manually setting bounds 
        promptInput = new JTextArea();
        generateButton = new JButton("Generate");
        codeOutput = new JTextArea();
        signout = new JButton("Logout");
        codeOutput.setFont(new Font("Consolas", Font.PLAIN, 16));
        promptInput.setFont(new Font("Consolas", Font.PLAIN, 16));
        codeOutput.setForeground(Color.BLUE);
        promptInput.setForeground(Color.BLUE);
    

        JScrollPane scrollPanePromptInput = new JScrollPane(promptInput);
        scrollPanePromptInput.setBounds(100, 50, 600, 200);
        

        JScrollPane scrollPane = new JScrollPane(codeOutput);

        scrollPane.setBounds(100, 400, 800, 400);

        this.add(scrollPane);
        this.add(scrollPanePromptInput);
        this.add(generateButton); // to diplay it
        this.add(signout);
        

        generateButton.setBounds(350, 300, 120, 40);
        signout.setBounds(1700, 20, 200, 60);

        scrollPane.setBounds(100, 400, 800, 400);

        LLMService llm = new LLMService();

        generateButton.addActionListener(e-> {
         String userPrompt = promptInput.getText();
         GeneratedCodeResponse response = llm.generateCode(userPrompt);
             try (Connection connection = DatabaseManager.getConnection()){
         DatabaseManager.insertData(user_id, promptInput.getText(), response.code, response.explanationInEnglishTermsAsForNewProgrammers, connection);
             }
             catch (SQLException e2){
                e2.printStackTrace();
             }
            
            codeOutput.setText(
                "CODE:\n\n" +
                response.code +
                "\n\nEXPLANATION:\n\n" +
                response.explanationInEnglishTermsAsForNewProgrammers
            );
        });

        signout.addActionListener(e-> {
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
    }





}
