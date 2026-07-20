//public class Example {
//
//    import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//
//import static javax.swing.SwingConstants.LEFT;
//
//    public class LoginWindow extends JPanel {
//        private JPanel window;
//        private JButton admin;
//        private JButton login;
//        private JButton register;
//        private JPanel adminPanel;
//        private JPanel loginPanel;
//        private JPanel regPanel;
//        private JPanel westPanel;
//        private JButton emp1;
//        private JButton emp2;
//        private JButton emp3;
//        private  JButton emp4;
//        private JLabel welcome;
//        private  JPanel intro;
//        private JLabel label;
//        private JPanel labelpanel;
//        private JPanel userpanel;
//
//        private JPanel  registerPanel;
//        private JPanel LogIn;
//        private JPanel adminLogin;
//        private  JButton comB;
//
////    private CompanyGUIReForm companyForReg;
//
//        public LoginWindow() {
////        super("Prescription rx");
//
//
//
//            window =new JPanel();
////        getContentPane().setBackground(Color.blue);
////        window.setOpaque(false);
//
////        companyForReg=new CompanyGUIReForm();
//            setLayout(new BorderLayout());
//
//
////        setExtendedState(JFrame.MAXIMIZED_BOTH);
////        setDefaultCloseOperation(EXIT_ON_CLOSE);
//
//
//            ImageIcon image =new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\Untitled.png");
//            ImageIcon Eastb=new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\NEW.png");
//            ImageIcon North=new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\users-gear.png");
//            emp1=new JButton();
//            emp2=new JButton(Eastb);
//
//            emp3=new JButton("ddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd");
//            emp4=new JButton();
//            welcome =new JLabel("WELL COME TO PRESCRIPTION RX \n CHAINS OF COMPANIES");
//
//
//            intro=new JPanel();
//            intro.setAlignmentX(Component.LEFT_ALIGNMENT);
//            intro.add(welcome);
//            intro.add(emp4);
//            intro.setBackground(Color.green);
//            Builpanel();
//            setWestPanel();
//            Register();
//            LogInInfo();
//            adminLog();
//
//
//            add(westPanel,BorderLayout.WEST);
//            add(emp3,BorderLayout.SOUTH);
//            add(intro,BorderLayout.NORTH);
//            add(window,BorderLayout.CENTER);
////        add(registerPanel,BorderLayout.EAST);
//            add(emp2,BorderLayout.EAST);
//            emp2.setVisible(true);
////        getContentPane().add(window
// ,BorderLayout.CENTER);
//
//
////        pack();
//
//            setVisible(true);
//        }
//        private void Builpanel()
//        {
//            ImageIcon adminImage = new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\admin(1).png");
//            ImageIcon loginImage = new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\users-gear.png");
//            ImageIcon labelImage = new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\users-gear.png");
//            ImageIcon regeisterImage = new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\clipboard-list.png");
////        ImageIcon image =new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\Untitled.png");
//            ImageIcon image =new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\Untitled.png");
//
//
//            window =new JPanel();
//
////        userpanel=new JPanel();
////        passwordpanel=new JPanel();
////
////        userButton=new JLabel("Userame:");
////        userText=new JTextField(15);
////        userpanel.add(userButton);
////        userpanel.add(userText);
//
////        password=new JLabel("Password");
////        userPassword=new JTextField(10);
////        passwordpanel.add(password);
////        passwordpanel.add(userPassword);
//
//            labelpanel=new JPanel();
//
//
//            adminPanel =new JPanel();
//            adminPanel.setLayout(new BorderLayout());
//
////        loginPanel=new JPanel();
////        loginPanel.setBackground(Color.lightGray);
//            JPanel WempButton=new JPanel();
//            JPanel EempButton=new JPanel();
//            JPanel NempButton=new JPanel();
//            JPanel SempButton=new JPanel();
//            JLabel Wb=new JLabel("                                                           ");
//            JLabel Eb=new JLabel("                                                 ");
//            JLabel Sb=new JLabel("                                                 ");
//            JLabel Nb=new JLabel("                                                           ");
//
//            WempButton.add(Wb);
//            EempButton.add(Eb);
//            SempButton.add(Sb);
//            NempButton.add(Nb);
//            regPanel=new JPanel();
//            regPanel.setBackground(Color.green);
//            label=new JLabel(image,SwingConstants.CENTER );
//            labelpanel.add(label);
//
//            admin=new JButton("ADMIN",adminImage);
////        admin.setIcon(image);
//            admin.setBackground(Color.green);
//            admin.addActionListener(new OptionsLogin());
//            login=new JButton("LOGIN",loginImage);
//            login.setBackground(Color.green);
//            login.addActionListener(new OptionsLogin());
//
//
////        loginPanel.add(login);
//            register=new JButton("REGISTER",regeisterImage);
//            register.setBackground(Color.GREEN);
//            regPanel.add(admin);
//            regPanel.add(login);
//            regPanel.add(register);
//            regPanel.setLayout(new GridLayout(3,1));
//            regPanel.setBackground(Color.white);
//
//            register.addActionListener(new OptionsLogin());
//
//            adminPanel.add(WempButton,BorderLayout.EAST);
//            adminPanel.add(NempButton,BorderLayout.WEST);
//            adminPanel.add(EempButton,BorderLayout.NORTH);
//            adminPanel.add(SempButton,BorderLayout.SOUTH);
//            adminPanel.add(regPanel,BorderLayout.CENTER);
//            adminPanel.setBorder(BorderFactory.createTitledBorder("lets start"));
//
//
//
//            window.add(labelpanel);
////        window.add(adminPanel);
////        window.add(loginPanel);
////        window.add(userpanel);
////        window.add(passwordpanel);
//            window.add(adminPanel);
//            window.setLayout(new GridLayout(2,1));
//            window.setBorder(BorderFactory.createMatteBorder(5,7,1,6,Color.lightGray));
//
//
//        }
//
//        public void setWestPanel()
//        {
//            westPanel=new JPanel();
//            JPanel label1panel=new JPanel();
//            JPanel label1pane2=new JPanel();
//            JPanel label1pane3=new JPanel();
//            JLabel label1 = new JLabel("WELLCOME BACK");
////        label1.setHorizontalTextPosition(5);
////        label1.setVerticalTextPosition(3);
//            JLabel label2 = new JLabel("BE PART OF US BY REGISTERING");
//            JLabel label3 = new JLabel("LOGIN IN TO YOUR ACCOUNT");
//            JLabel label4 = new JLabel("YOUR ACCOUNT");
//            label1panel.add(label1);
//            label1pane2.add(label2);
//            label1pane2.add(label4);
//            label1pane3.add(label3);
//            label1panel.setBackground(Color.white);
//            label1pane2.setBackground(Color.white);
//            label1pane3.setBackground(Color.white);
//            westPanel.add(label1panel);
//            westPanel.add(label1pane2);
//            westPanel.add(label1pane3);
//            westPanel.setLayout(new GridLayout(3,1));
//
//        }
//
//        public void Register()
//        {
//            registerPanel= new JPanel();
//            ImageIcon compImage=new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\company.png");
//            ImageIcon pharImage=new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\pharmacy.png");
//            ImageIcon doctImage=new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\doctor.png");
//            ImageIcon regimage=new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\account(2).png");
//            JLabel regLabel=new JLabel(regimage);
//            JPanel refImage=new JPanel();
//            refImage.add(regLabel);
//            JPanel labelRegpsnel=new JPanel();
//            JPanel infoButtonPanel=new JPanel();
//            JLabel reg=new JLabel("Register as");
//            labelRegpsnel.add(reg);
//            comB=new JButton("Company",compImage);
////        RegisterOptions listener=new RegisterOptions();
////        listener=new RegisterOptions();
//            comB.addActionListener(new RegisterOptions());
//            comB.setBackground(Color.white);
//            JButton pharB=new JButton("Pharmacy",pharImage);
//            pharB.setBackground(Color.white);
//            JButton docB=new JButton("Doctor",doctImage);
//            docB.setBackground(Color.white);
//            infoButtonPanel.setLayout(new GridLayout(3,1));
//            infoButtonPanel.setBorder(BorderFactory.createTitledBorder("Register as:"));
//            infoButtonPanel.add(comB);
//            infoButtonPanel.add(pharB);
//            infoButtonPanel.add(docB);
//
////        registerPanel.add(labelRegpsnel);
//            registerPanel.add(reg);
////        registerPanel.add(refImage);
//            registerPanel.add(regLabel);
//            registerPanel.add(infoButtonPanel);
//            registerPanel.setLayout(new GridLayout(3,1));
//            registerPanel.setBorder(BorderFactory.createMatteBorder(2,3,3,3,Color.cyan));
//            registerPanel.setBorder(BorderFactory.createTitledBorder("Lets Corraborate by Joining Rx prescriptions \nchains of pharmacies"));
////        pack();
//
//        }
//        public class RegisterOptions implements ActionListener
//        {
//            CompanyGUIReForm companyForReg;
//            LoginWindow loginWindow;
//            JPanel windownavigate;
//            public void actionPerformed(ActionEvent e)
//            {
//                CardLayout Layout=new CardLayout();
//                windownavigate=new JPanel(Layout);
//                loginWindow=new LoginWindow();
//                companyForReg=new CompanyGUIReForm();
//                windownavigate.add(companyForReg);
//                windownavigate.add(loginWindow);
//                Layout.next(windownavigate);
//
//
////            setVisible(false);
////            layout1.next(wi);
////            next(companyForReg);
////            add(companyForReg,BorderLayout.CENTER);
//            }
//        }
//        public void LogInInfo()
//        {
//            LogIn=new JPanel();
//            LogIn.setLayout(new BorderLayout());
//
//            JPanel options =new JPanel();
//            options.setBorder(BorderFactory.createTitledBorder("Log in as?"));
//            options.setLayout(new GridLayout(3,1));
//
//            ButtonGroup group =new ButtonGroup();
//            JRadioButton comapany=new JRadioButton("Company");
//            JRadioButton pharmacy=new JRadioButton("Pharmacy");
//            JRadioButton doctor=new JRadioButton("Doctor");
//            group.add(comapany);
//            group.add(pharmacy);
//            group.add(doctor);
//
//            options.add(comapany);
//            options.add(pharmacy);
//            options.add(doctor);
//
//            JPanel inflog=new JPanel();
//            inflog.setLayout(new GridLayout(10,1));
//
//            JPanel labepanel=new JPanel(); // added to inflog panel
//            JLabel inf=new JLabel("You are logging in ");
//            labepanel.add(inf);
//
//
//
//            JLabel user=new JLabel("Username");
//            JLabel passw=new JLabel("Password");
//            JTextField username=new JTextField(40);
//            JTextField password=new JTextField(10);
//
//            JPanel fgotPa_logIn=new JPanel();  //added to inflogin panel
//            JButton forgot =new JButton("Forgot password?");
//            forgot.setBorder(BorderFactory.createEmptyBorder());
//            forgot.setBackground(null);
//            forgot.setForeground(Color.blue);
//            JButton loGin=new JButton("Login");
//            fgotPa_logIn.add(forgot);
//            fgotPa_logIn.add(loGin);
//
//
//            inflog.add(labepanel);
////        inflog.add(filIn);
//            inflog.add(user);
//            inflog.add(username);
//            inflog.add(passw);
//            inflog.add(password);
//            inflog.add(fgotPa_logIn);
//
//            ImageIcon image=new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\manager.png");
//            JLabel imageL=new JLabel(image);
//
//            LogIn.add(options,BorderLayout.EAST);
//            LogIn.add(imageL,BorderLayout.NORTH);
//            LogIn.add(inflog,BorderLayout.WEST);
//
//
//        }
//        public void adminLog()
//        {
//
//            adminLogin=new JPanel();
//            adminLogin.setLayout(new BorderLayout());
//
//            JPanel inflog=new JPanel();
//            inflog.setLayout(new GridLayout(12,1));
//
//            JPanel labepanel=new JPanel(); // added to inflog panel
//            JLabel inf=new JLabel("provide your datails ");
//            labepanel.add(inf);
//
//
//
//            JLabel user=new JLabel("Username");
//            JLabel passw=new JLabel("Password");
//            JTextField username=new JTextField(40);
//            JTextField password=new JTextField(10);
//
//            JPanel fgotPa_logIn=new JPanel();  //added to inflogin panel
//            JButton forgot =new JButton("Forgot password?");
//            forgot.setBorder(BorderFactory.createEmptyBorder());
//            forgot.setBackground(null);
//            forgot.setForeground(Color.blue);
//            JButton loGin=new JButton("Login");
//            fgotPa_logIn.add(forgot);
//            fgotPa_logIn.add(loGin);
//
//
//            inflog.add(labepanel);
////        inflog.add(filIn);
//            inflog.add(user);
//            inflog.add(username);
//            inflog.add(passw);
//            inflog.add(password);
//            inflog.add(fgotPa_logIn);
//
//            ImageIcon image=new ImageIcon("C:\\Users\\USER\\Desktop\\PrescriptionRX_Database\\Icons\\administrator.png");
//            JLabel imageL=new JLabel(image);
//
//            adminLogin.add(imageL,BorderLayout.NORTH);
//            adminLogin.add(inflog,BorderLayout.CENTER);
//
//
//        }
//
//        public class OptionsLogin implements ActionListener
//        {
//            public void actionPerformed(ActionEvent e)
//            {
//                if(e.getSource()==register){
//                    emp2.setVisible(false);
//                    LogIn.setVisible(false);
//                    adminLogin.setVisible(false);
//                    add(registerPanel,BorderLayout.EAST);
//
//                    registerPanel.setVisible(true);}
//                else if (e.getSource()==login)
//                {
//                    registerPanel.setVisible(false);
//                    emp2.setVisible(false);
//                    adminLogin.setVisible(false);
//                    add(LogIn,BorderLayout.EAST);
//                    LogIn.setVisible(true);
//                }
//                else if (e.getSource()==admin)
//                {
//                    registerPanel.setVisible(false);
//                    LogIn.setVisible(false);
//                    emp2.setVisible(false);
//                    add(adminLogin,BorderLayout.EAST);
//                    adminLogin.setVisible(true);
//                }
//            }
//        }
////    public static void main(String[] args)
////    {
////        new LoginWindow();
////    }
//    }
//    and..import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//
//    public class MainProgramGUI  {
////   public static CardLayout layout1;
//
//        public static void main(String[] args)
//        {
//            JFrame frame=new JFrame();
//            frame.setTitle("Prescriptions RX");
////        loginWindow.adminLog();
////        loginWindow.setWestPanel();
//
//            frame.setLayout(new BorderLayout());
//            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
//            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
////        frame.setLayout(new BorderLayout());
////
////         layout1=new CardLayout();
//            JPanel windownavigate=new JPanel();
//            CompanyGUIReForm companyForReg=new CompanyGUIReForm();
//
//            LoginWindow loginWindow=new LoginWindow();
//            windownavigate.setLayout(new BorderLayout());
//
////
//            windownavigate.add(companyForReg,BorderLayout.CENTER);
//            windownavigate.add(loginWindow,BorderLayout.CENTER);
////
////
//            frame.getContentPane().add(windownavigate,BorderLayout.CENTER);
//            frame.pack();
//
//            frame.setVisible(true);
//
//        }
////    public class RegisterOptions implements ActionListener
////    {
////        private CompanyGUIReForm companyForReg;
////       private LoginWindow loginWindow;
////        public void actionPerformed(ActionEvent e)
////        {
////           companyForReg=new CompanyGUIReForm();
////           loginWindow=new LoginWindow();
//////            add(companyForReg,BorderLayout.CENTER);
////            layout1.next(companyForReg);
////
////        }
//    }
//
//    I want Registrationoptions to swicth panels
//}
