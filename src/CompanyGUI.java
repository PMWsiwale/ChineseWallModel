import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CompanyGUI extends JPanel {
    private JPanel statusPanel;
    private JPanel supplyCom_Panel;
    private JCheckBox ceo;
    private JCheckBox middleManger;
    private JCheckBox lowermanger;
    private JButton strategicSp;
    private JButton agreementSp;
    private JButton productsSR;

    private JButton strategicPP;

    private JButton agreementPP;
    private JButton productsPP;
    private JButton logout;

    public static CEO ceo1=new CEO();
    public static  LowerManager lowerManager=new LowerManager();
    public  static MiddleManager middleManager=new MiddleManager();




    public CompanyGUI()
    {

       setLayout(new FlowLayout());

       statusdata();
       supplyCom();
//       try {

//       }catch (Exception e)
//       {
//           System.out.printf("ERRor:" + e);
//       }

       add(statusPanel,new FlowLayout(FlowLayout.LEFT));
       add(supplyCom_Panel,new FlowLayout(FlowLayout.RIGHT));

       setVisible(true);
//        changeStatus();
    }

    public void statusdata()
    {
        statusPanel=new JPanel();
        statusPanel.setLayout(new GridLayout(2,1));

        JPanel lablepanel=new JPanel();
        lablepanel.setLayout(new GridLayout(2,1));
        JLabel labelStatus=new JLabel("Status");
        labelStatus.setForeground(Color.green);
        labelStatus.setFont(new Font("Arial",Font.BOLD,25));
        JLabel infoLabel=new JLabel("You are Logged in As:");
        lablepanel.add(labelStatus);
        lablepanel.add(infoLabel);

        JPanel checkBoxpanel=new JPanel();
        checkBoxpanel.setLayout(new GridLayout(4,1));
         ceo=new JCheckBox("Manager-CEO");
        middleManger=new JCheckBox("Middle Manager");

        middleManger.setEnabled(false);
         lowermanger=new JCheckBox("Lower Manager");
         lowermanger.setEnabled(false);
         ceo.setSelected(true);
        logout=new JButton("LogOut");
        logout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainProgram.layout.show(MainProgram.windowNavigate,"window 1");
            }
        });
//        logout.setBackground(Color.blue);
        logout.setForeground(Color.blue);
        checkBoxpanel.add(ceo);
        checkBoxpanel.add(middleManger);
        checkBoxpanel.add(lowermanger);
        checkBoxpanel.add(logout);


        statusPanel.add(lablepanel);
        statusPanel.add(checkBoxpanel);


    }
    public void supplyCom()
    {
        supplyCom_Panel=new JPanel();
        supplyCom_Panel.setLayout(new GridLayout(2,1));

        JPanel titlePanel=new JPanel();
        JLabel label=new JLabel("Trade Kings Supply Company Secrets");
        label.setFont(new Font("Arial",Font.BOLD,30));
        label.setForeground(Color.cyan);
        titlePanel.add(label);

        JPanel serviceCom=new JPanel();
        serviceCom.setLayout(new GridLayout(4,1));

        JLabel shopRite=new JLabel("SHOPRITE");
        shopRite.setFont(new Font("Arial",Font.ITALIC,20));
        shopRite.setForeground(Color.red);

        JLabel pandP=new JLabel("P'and pay");
        pandP.setFont(new Font("Arial",Font.ITALIC,20));
        pandP.setForeground(Color.red);


        ShopriteButton shopriteButton=new ShopriteButton();
        strategicSp=new JButton("Strategic Plans");
        strategicSp.addActionListener(shopriteButton);
        agreementSp=new JButton("AgreeMent Policy");
        agreementSp.addActionListener(shopriteButton);
        productsSR=new JButton("Products Supplied");
        productsSR.addActionListener(shopriteButton);

        PandPay pandPay=new PandPay();
        strategicPP=new JButton("Strategic Plans");
        strategicPP.addActionListener(pandPay);
        agreementPP=new JButton("AgreeMent Policy");
        agreementPP.addActionListener(pandPay);
        productsPP=new JButton("Products Supplied");
        productsPP.addActionListener(pandPay);

        serviceCom.add(shopRite);
        serviceCom.add(pandP);
        serviceCom.add(strategicSp);
        serviceCom.add(strategicPP);
        serviceCom.add(agreementSp);
        serviceCom.add(agreementPP);
        serviceCom.add(productsSR);
        serviceCom.add(productsPP);

        supplyCom_Panel.add(titlePanel);
        supplyCom_Panel.add(serviceCom);



    }
    public class ShopriteButton implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource()==strategicSp) {


                    try {

                        if (ceo1.Verify() == true) {
                            if (ceo1.getCompanyName().equals("Shoprite") && ceo1.getUsername().equals("CEO")) {

                                MainProgram.textCompGUI.setVisible(true);

//                            WindowNavigate.combinedPanel.add(textCompGUI);
                                System.out.printf("Company Name Stutas" + ceo1.Verify());
                                System.out.printf("Name:" + ceo1.getCompanyName());

                            }
                        }
                    } catch (Exception rr)
                    {


                        JOptionPane.showMessageDialog(null, "Error!! You can't access This Information \n " +
                                "You are Not A CEO \n" +
                                "Of SHOPRITE Company", "Access Denied", JOptionPane.ERROR_MESSAGE);

                    }

            }
            else if (e.getSource()==agreementSp) {
                try {
                    if (middleManager.Verify() == true) {
                        if (middleManager.getCompanyName().equals("Shoprite") && middleManager.getUsername().equals("Middle Manager")) {

                            MainProgram.textCompGUI.setVisible(true);

//                            WindowNavigate.combinedPanel.add(textCompGUI);

                        }


                    }
                } catch (Exception rr)
                {
                    JOptionPane.showMessageDialog(null, "Error!! You can't access This Information \n " +
                            "You are not a Middle Manager \n" +
                            "of SHOPRITE Company", "Access Denied", JOptionPane.ERROR_MESSAGE);

                }
            }
            else if(e.getSource()==productsSR)
            {
                try {
                    if (lowerManager.Verify() == true) {
                        if (lowerManager.getCompanyName().equals("Shoprite") && lowerManager.getUsername().equals("Lower Manager")) {

                            MainProgram.textCompGUI.setVisible(true);

//                            WindowNavigate.combinedPanel.add(textCompGUI);

                        }


                    }
                } catch (Exception rr)
                {
                    JOptionPane.showMessageDialog(null, "Error!! You can't access This Information \n" +
                            "You are Not a Lower Manager \n" +
                            "Of SHOPRITE COMPANY", "Access Denied", JOptionPane.ERROR_MESSAGE);

                }
            }



        }
    }
    class PandPay implements  ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource()==strategicPP) {


                try {

                    if (ceo1.Verify() == true) {
                        if (ceo1.getCompanyName().equals("Pick and Pay") && ceo1.getUsername().equals("CEO")) {

                            MainProgram.textCompGUI.setVisible(true);

//                            WindowNavigate.combinedPanel.add(textCompGUI);
                            System.out.printf("Company Name Stutas" + ceo1.Verify());
                            System.out.printf("Name:" + ceo1.getCompanyName());

                        }
                    }
                } catch (Exception rr)
                {


                    JOptionPane.showMessageDialog(null, "Error!! You can't access This Information \n" +
                            "you are not a CEO \n" +
                            "of Pick and Pay Company", "Access Denied", JOptionPane.ERROR_MESSAGE);

                }

            }
            else if (e.getSource()==agreementPP) {
                try {
                    if (middleManager.Verify() == true) {
                        if (middleManager.getCompanyName().equals("Pick and Pay") && middleManager.getUsername().equals("Middle Manager")) {

                            MainProgram.textCompGUI.setVisible(true);

//                            WindowNavigate.combinedPanel.add(textCompGUI);

                        }


                    }
                } catch (Exception rr)
                {
                    JOptionPane.showMessageDialog(null, "Error!! You can't access This Information \n" +
                            "you are not a Middle Manager \n" +
                            "of Pick and Pay Company", "Access Denied", JOptionPane.ERROR_MESSAGE);

                }
            }
            else if(e.getSource()==productsPP)
            {
                try {
                    if (lowerManager.Verify() == true) {
                        if (lowerManager.getCompanyName().equals("Pick and Pay") && lowerManager.getUsername().equals("Lower Manager")) {

                            MainProgram.textCompGUI.setVisible(true);

//                            WindowNavigate.combinedPanel.add(textCompGUI);

                        }


                    }
                } catch (Exception rr)
                {
                    JOptionPane.showMessageDialog(null, "Error!! You can't access This Information \n" +
                            "You are Not a Lower Manager \n" +
                            "Of Pick and Pay", "Access Denied", JOptionPane.ERROR_MESSAGE);

                }
            }
        }
    }
    public void changeStatus()
    {
//        try {


//            CEO ceo1 = new CEO();
//            LowerManager lowerManager = new LowerManager();
            MiddleManager middleManager = new MiddleManager();

            if (middleManager.Verify()==true) {
//            d(ceo);
//            checkBoxpanel.add(middleManger);
//            checkBoxpanel.add(lowermanger);
                middleManger.setEnabled(true);
                if(middleManger.isSelected()==false)
                {
                    middleManger.setSelected(true);
                }
//                middleManger.setSelected(true);
//                ceo.setSelected(false);
//                ceo.setEnabled(false);
//                lowermanger.setEnabled(true);
//            }
//        }catch (Exception e)
//        {
//            System.out.printf("ERRor"+ e);
        }

    }
}
