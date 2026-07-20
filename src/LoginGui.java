import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginGui extends JPanel {
    private JPanel addnamesP_Centre;
    private JPanel moreDetailsP_South;
    private JButton login;

    private   JTextField companyName;
    private JTextField user;
    private JPasswordField password;
    public LoginGui()
    {


//        BorderLayout borderLayout=new BorderLayout();
        setLayout(new BorderLayout());
        addNames();
        moreDetails();

        add(addnamesP_Centre,BorderLayout.CENTER);
        add(moreDetailsP_South,BorderLayout.SOUTH);


        setVisible(true);



    }
    public void addNames()
    {

        addnamesP_Centre=new JPanel();
        addnamesP_Centre.setLayout(new GridLayout(4,2));

        JLabel Com_name=new JLabel("Company Name");
        companyName=new JTextField();
        companyName.setToolTipText("Enter The Name Of Your Company ");
        companyName.getToolTipText();

        JLabel username=new JLabel("UserName");
        user=new JTextField();
        user.setToolTipText("Enter The Name Of Your Position ");
        user.getToolTipText();

        JLabel pass=new JLabel("Password");
        password=new JPasswordField();
        password.setColumns(10);
        JButton log=new JButton("Login");
        log.setVisible(false);
        final int width=10;
        final int hieght=3;

        password.setSize(width,hieght);

        addnamesP_Centre.add(Com_name);
        addnamesP_Centre.add(companyName);
        addnamesP_Centre.add(username);
        addnamesP_Centre.add(user);
        addnamesP_Centre.add(pass);
        addnamesP_Centre.add(password);
        addnamesP_Centre.add(log);

    }
    public void moreDetails()
    {
        moreDetailsP_South=new JPanel();
//        setLayout(new FlowLayout(FlowLayout.LEFT,40,0));
        moreDetailsP_South.setLayout(new FlowLayout(FlowLayout.LEFT, 40, 0)); // Set layout for moreDetailsP_South


        JCheckBox remeber=new JCheckBox("Remember Me?");
        login =new JButton("Login");
        Validate validate=new  Validate();
        login.addActionListener(new Validate());

        login.setToolTipText("Click to login into the system");
        login.getToolTipText();

        moreDetailsP_South.add(remeber);
        moreDetailsP_South.add(login);

    }
    class Validate implements ActionListener{

            @Override
            public void actionPerformed(ActionEvent e) {
//                private   JTextField companyName;
//                private JTextField user;
//                private JPasswordField password;

                String companyname= companyName.getText();
                String username=user.getText();
                char[] passwword=password.getPassword();
                String PasWordCon=new String(passwword);

                CEO ceo =new CEO();
                ceo.setCompanyName(companyname);
                ceo.setUsername(username);
                ceo.setPassword(PasWordCon);

                MiddleManager middleManager=new MiddleManager();
                middleManager.setCompanyName(companyname);
                middleManager.setUsername(username);
                middleManager.setPassword(PasWordCon);

                LowerManager lowerManager=new LowerManager();
                lowerManager.setCompanyName(companyname);
                lowerManager.setUsername(username);
                lowerManager.setPassword(PasWordCon);
                System.out.printf("password:" + PasWordCon + "  Name-----"+ ceo.getCompanyName());

                if (lowerManager.Verify() == true)
                {
                    MainProgram.layout.show(MainProgram.windowNavigate,"window 2");
                    CompanyGUI.lowerManager.setCompanyName(companyname);
                    CompanyGUI.lowerManager.setUsername(username);
                }
                else if (ceo.Verify()==true) {
                    MainProgram.layout.show(MainProgram.windowNavigate,"window 2");
                    CompanyGUI.ceo1.setCompanyName(companyname);
                    CompanyGUI.ceo1.setUsername(username);
                }
                else if (middleManager.Verify()==true)
                {
                    MainProgram.layout.show(MainProgram.windowNavigate,"window 2");
                    CompanyGUI.middleManager.setCompanyName(companyname);
                    CompanyGUI.middleManager.setUsername(username);
                }
                else {
                    JOptionPane.showMessageDialog(null,"Incorrect Credentials","ERROR",JOptionPane.ERROR_MESSAGE);
                }


            }
        }



}
