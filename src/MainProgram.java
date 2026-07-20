import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import java.awt.*;

public class MainProgram {
    public  static CardLayout layout;
    public static  JPanel windowNavigate;
    public static TextCompGUI textCompGUI;


    public static void main(String[] args)
    {

            JFrame frame=new JFrame();
            frame.setTitle("Chines Model");
//        loginWindow.adminLog();
//        loginWindow.setWestPanel();

            frame.setLayout(new BorderLayout());
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
//        frame.setSize(300,400);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        LoginGui loginGui=new LoginGui();
        JPanel container=new JPanel();
        container.setLayout(new GridLayout());



        Border boad=BorderFactory.createEmptyBorder(300,400,300,400);

        Border titledb=BorderFactory.createTitledBorder(boad,"Login",2,2);
        loginGui.setBorder(titledb);


        container.add(loginGui,BorderLayout.CENTER);
        loginGui.setBackground(Color.LIGHT_GRAY);

        CompanyGUI companyGUI=new CompanyGUI();
        textCompGUI=new TextCompGUI();

        JPanel combinedPanel=new JPanel();
        combinedPanel.setLayout(new GridLayout(2,1));

        combinedPanel.add(companyGUI);
        combinedPanel.add(textCompGUI);

       layout=new CardLayout();
       windowNavigate=new JPanel(layout);

        windowNavigate.add(loginGui,"window 1");
        windowNavigate.add(combinedPanel,"window 2");

//        layout.show(windowNavigate,"window 1");


        frame.add(windowNavigate);



        frame.pack();
        frame.setVisible(true);
    }
}
