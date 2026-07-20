import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class WindowNavigate extends JPanel {

    public static CardLayout layout;
    public static  JPanel combinedPanel;
    public  WindowNavigate()
    {

        LoginGui loginGui=new LoginGui();
        JPanel container=new JPanel();
        container.setLayout(new GridLayout());



        Border boad=BorderFactory.createEmptyBorder(300,400,300,400);

        Border titledb=BorderFactory.createTitledBorder(boad,"Login",2,2);
        loginGui.setBorder(titledb);


        container.add(loginGui,BorderLayout.CENTER);
        loginGui.setBackground(Color.LIGHT_GRAY);

        CompanyGUI companyGUI=new CompanyGUI();
//        TextCompGUI textCompGUI=new TextCompGUI();

//        combinedPanel=new JPanel();
//        combinedPanel.setLayout(new GridLayout(2,1));

//        combinedPanel.add(companyGUI);
//        combinedPanel.add(textCompGUI);

        layout=new CardLayout();
        new JPanel(layout);

        add(loginGui,"window 1");
        add(combinedPanel,"window 2");

//        layout.show(windowNavigate,"window 1");


    }


}
