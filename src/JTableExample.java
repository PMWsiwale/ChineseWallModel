import javax.swing.*;
import java.awt.*;

public class JTableExample {
    public static void main(String[] args)
    {
        JFrame frame =new JFrame("Jtable Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//  Defie header columns
        String[] columnsHeader={"ShopRite","Pic and pay"};
//        Define the data
        JButton button=new JButton("plans");
        Object[][] data= {{"Stategic plans ","Strategic plans"},
                {"AgreeMent Policy", "Agreement Policy"} ,
                {"Products Supplied","Products Supplied"}
        };

//        Create Table
        JTable table=new JTable(data,columnsHeader);
//        Add table to scrollpane

        JScrollPane jScrollPane=new JScrollPane(table);
        CompanyGUI companyGUI=new CompanyGUI();
        JPanel panel=new JPanel();
        panel.setLayout(new GridLayout(2,1));

        TextCompGUI textCompGUI=new TextCompGUI();

        panel.add(companyGUI);
//        panel.add(jScrollPane);
        panel.add(textCompGUI);

        frame.add(panel);

        frame.setSize(400,400);
        frame.setVisible(true);

    }
}
