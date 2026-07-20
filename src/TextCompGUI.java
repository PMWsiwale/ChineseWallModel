import javax.swing.*;
import java.awt.*;

public class TextCompGUI extends JPanel {
   private JTextArea textArea;
   private JLabel secretInfLable;
   private JLabel companyName;
   private   JPanel tPanel;
   private JPanel textPanel;

   public TextCompGUI()
   {
       setLayout(new GridLayout(2,1));
       setBorder(BorderFactory.createEmptyBorder(0,100,40,100));

//       setBackground(Color.LIGHT_GRAY);

       comTitle();
       TextUpdate();

//       add(tPanel);
       add(companyName);
       add(textPanel);

       setVisible(false);


   }
   public void comTitle()
   {
//       tPanel=new JPanel();
       companyName=new JLabel("SHOPRITE Information");
       companyName.setFont(new Font("Arial",Font.BOLD,24));
       companyName.setForeground(Color.red);




   }
   public void TextUpdate()
   {
        textPanel=new JPanel();
       textPanel.setLayout(new GridLayout(2,1));

       JPanel secrePanel=new JPanel();
       secretInfLable=new JLabel("Agreement Policy");
       secretInfLable.setFont(new Font("Arial",Font.BOLD,14));
       secretInfLable.setForeground(Color.blue);
       secrePanel.add(secretInfLable);

       textArea=new JTextArea(20,100);
       textArea.setFont(new Font("Arial",Font.ITALIC,20));
//       textArea.setLineWrap(true);
       textArea.setWrapStyleWord(true);
//       textArea.setBackground(Color.blue);
       textArea.setText("""
               Purpose
               The purpose of this trading policy is to ensure that all trading activities conducted by the company are done in a fair, transparent, and compliant manner.
               Scope
               This policy applies to all employees, officers, and directors of the company who are involved in trading activities.
               Policy
               1. Trading Authorization: All trading activities must be authorized by the designated trading authority.
               2. Trading Limits: Trading limits will be set for each trading activity, and employees must adhere to these limits.
               3. Risk Management: The company will implement risk management strategies to minimize potential losses.
                              
               """);
       for (int i =0;i<50;i++)
       {
           textArea.append("\nLine " + i);
       }
       JScrollPane scrollPane=new JScrollPane();
//       scrollPane.add(textArea);

       textPanel.add(secrePanel);
//       textPanel.add(scrollPane);
       textPanel.add(textArea);




   }
}
