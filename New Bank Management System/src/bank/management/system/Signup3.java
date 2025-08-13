package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup3 extends JFrame implements ActionListener {

    JRadioButton a1, a2 , a3, a4 ;

    JCheckBox s1, s2, s3, s4, s5, s6;

    JButton submit , cancel;

    String formno;

    Signup3( String formno) {
        this.formno= formno;

        // Bank logo

        ImageIcon img1 = new ImageIcon(ClassLoader.getSystemResource("Icon/bank.png"));
        Image i = img1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i);
        JLabel image = new JLabel(i2);
        image.setBounds(150, 5, 100, 100);
        add(image);


        // page 3

        JLabel l1 = new JLabel("Page 3");
        l1.setFont(new Font("Raleway" , Font.BOLD, 22));
        l1.setBounds(300, 50,400,40);
        add(l1);



        // Account Details

        JLabel l2 = new JLabel("Account Details");
        l2.setFont(new Font("Raleway" , Font.BOLD, 22));
        l2.setBounds(300, 80,400,40);
        add(l2);


        // Account Types

        JLabel l3 = new JLabel("Account Type: ");
        l3.setFont(new Font("Raleway" , Font.BOLD, 18));
        l3.setBounds(100, 160,400,40);
        add(l3);


        // 1.saving Account

        a1 = new JRadioButton("Saving Account");
        a1.setFont(new Font("Raleway" , Font.BOLD, 15));
        a1.setBounds(100 , 200, 150 , 30);
        a1.setBackground(new Color(215 , 252 , 252));
        add(a1);

        // 2.Fixed Deposit Account:

        a2 = new JRadioButton("Fixed Deposit Account");
        a2.setFont(new Font("Raleway" , Font.BOLD, 15));
        a2.setBounds(360, 200 , 200 , 30);
        a2.setBackground(new Color(215 , 252, 252));
        add(a2);

        // 3. Current Account:

        a3 = new JRadioButton("Current Account");
        a3.setFont(new Font("Raleway" , Font.BOLD, 15));
        a3.setBounds(100 , 230 , 200 , 30);
        a3.setBackground(new Color(215 , 252, 252));
        add(a3);

        // 4. Joint Account:

        a4 = new JRadioButton("joint Account");
        a4.setFont(new Font("Raleway" , Font.BOLD, 15));
        a4.setBounds(360 , 230 , 150 , 30);
        a4.setBackground(new Color(215 , 252, 252));
        add(a4);

        // Grouping All four Account Buttons

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(a1);
        buttonGroup.add(a2);
        buttonGroup.add(a3);
        buttonGroup.add(a4);


        // Card Number

        JLabel l4 = new JLabel("Card Number: ");
        l4.setFont(new Font("Raleway" , Font.BOLD, 18));
        l4.setBounds(100 , 270 , 200, 30);
        add(l4);

        JLabel l5 = new JLabel("(Your 16-digit Card Number)");
        l5.setFont(new Font("Raleway" , Font.BOLD , 10));
        l5.setBounds(100 , 290, 200 ,30);
        add(l5);

        JLabel l6 = new JLabel("XXXX-XXXX-XXXX-4145");
        l6.setFont(new Font("Raleway" , Font.BOLD, 16));
        l6.setBounds(360,275,250,30);
        add(l6);


        JLabel l7 = new JLabel("(It would shows on your atm card/cheque Book statements)");
        l7.setFont(new Font("Raleway" , Font.BOLD , 10));
        l7.setBounds(360 , 290, 500 ,30);
        add(l7);

        // PIN Number

        JLabel l8 = new JLabel("PIN: ");
        l8.setFont(new Font("Raleway" , Font.BOLD, 18));
        l8.setBounds(100 , 320 , 200, 30);
        add(l8);

        JLabel l9 = new JLabel("(4-digit Password )");
        l9.setFont(new Font("Raleway" , Font.BOLD , 10));
        l9.setBounds(100 , 340, 200 ,30);
        add(l9);


        JLabel l10 = new JLabel("XXXX");
        l10.setFont(new Font("Raleway" , Font.BOLD, 18));
        l10.setBounds(360 , 320 , 200, 30);
        add(l10);


        // Services Required

        JLabel l11 = new JLabel("Services Required: ");
        l11.setFont(new Font("Raleway" , Font.BOLD, 18));
        l11.setBounds(100 , 370 , 200, 30);
        add(l11);

        s1 = new JCheckBox("ATM Card");
        s1.setBackground(new Color(215, 252, 252));
        s1.setFont(new Font("Raleway" , Font.BOLD, 16));
        s1.setBounds(100, 400 ,200 ,30);
        add(s1);

        s2 = new JCheckBox("Check Book");
        s2.setBackground(new Color(215, 252, 252));
        s2.setFont(new Font("Raleway" , Font.BOLD, 16));
        s2.setBounds(360, 400 ,200 ,30);
        add(s2);

        s3 = new JCheckBox("Mobile Banking");
        s3.setBackground(new Color(215, 252, 252));
        s3.setFont(new Font("Raleway" , Font.BOLD, 16));
        s3.setBounds(100, 430 ,200 ,30);
        add(s3);

        s4 = new JCheckBox("Internet Banking");
        s4.setBackground(new Color(215, 252, 252));
        s4.setFont(new Font("Raleway" , Font.BOLD, 16));
        s4.setBounds(360, 430 ,200 ,30);
        add(s4);


        s5 = new JCheckBox("SMS Alert");
        s5.setBackground(new Color(215, 252, 252));
        s5.setFont(new Font("Raleway" , Font.BOLD, 16));
        s5.setBounds(100, 460 ,200 ,30);
        add(s5);

        s6 = new JCheckBox("E-mail Alert");
        s6.setBackground(new Color(215, 252, 252));
        s6.setFont(new Font("Raleway" , Font.BOLD, 16));
        s6.setBounds(360, 460 ,200 ,30);
        add(s6);

        JCheckBox s7 = new JCheckBox("I here by declares that the above entered details are correct to the best of my Knowledge. ", true);
        s7.setBackground(new Color(215, 252, 252));
        s7.setFont(new Font("Raleway" , Font.BOLD, 16));
        s7.setBounds(100, 570 ,800 ,20);
        add(s7);



        JLabel l12 =new JLabel("Form No: ");
        l12.setFont(new Font("Raleway", Font.BOLD, 14));
        l12.setBounds(680, 10, 200, 30);
        add(l12);

        JLabel l13 =new JLabel(formno);
        l13.setFont(new Font("Raleway", Font.BOLD, 14));
        l13.setBounds(750, 10, 100, 30);
        add(l13);


        // submit Button

        submit = new JButton("Submit");
        submit.setFont(new Font("Raleway" , Font.BOLD, 14));
        submit.setBounds(250, 650, 100,30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        add(submit);



        // Cancel Button

        cancel = new JButton("Cancel");
        cancel.setFont(new Font("Raleway" , Font.BOLD, 14));
        cancel.setBounds(420, 650, 100,30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        add(cancel);




        // Layout

        getContentPane().setBackground(new Color(215,252,252));
        setSize(850 , 800);
        setLayout(null);
        setLocation(400,20);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {


        // Getting all Data

        String acctype = null;
        if(a1.isSelected()){
            acctype = "Saving Account";

        } else if (a2.isSelected()) {
            acctype = "Fixed Deposit Account";

        } else if (a3.isSelected()) {
            acctype = " Current Account";

        } else if (a4.isSelected()) {
            acctype = " joint Account";
        }


        Random ran = new Random();
        long first7 = (ran.nextLong() % 90000000L) + 1409963000000000L;
        String cardno = "" + Math.abs(first7);

        long first3 = (ran.nextLong() % 9000L)+ 1000L;
        String pin = "" + Math.abs(first3);


        String service = "" ;

        if(s1.isSelected()) {

            service = service + "ATM Card" ;
        } else if (s2.isSelected()) {

            service = service + "Check Book" ;
        } else if (s3.isSelected()) {

            service = service + "Mobile Banking" ;

        } else if (s4.isSelected()) {
            service = service + "Internet Banking ";

        } else if (s5.isSelected()) {
            service = service + "SMS Alert" ;


        } else if (s6.isSelected()) {
            service = service + "E-mail Alert" ;
        }

        try {
            if(e.getSource() == submit) {
                if( acctype.equals("")) {
                    JOptionPane.showMessageDialog(null , "Fill all the fields");
                }
                else {
                    Conn c1 = new Conn();
                    String q1 = "insert into Signupthree values('" + formno+"' , '  " +acctype+"' , ' "+cardno+"' , '"+pin+"' , '"+service+"')";
                    String q2 = "insert into login values (' "+formno+"' , '"+cardno+"' , '"+pin+"')";
                    c1.statement.executeUpdate(q1);
                    c1.statement.executeUpdate(q2);
                    JOptionPane.showMessageDialog(null , "Card Number: " + cardno+"\n Pin : " + pin  );
                    new Deposit(pin);
                    setVisible(false);
                }
            }
            else if (e.getSource() == cancel) {
                System.exit(0);

            }

        }catch (Exception E){
            E.printStackTrace();

        }




    }

    public static void main(String [] args) {
        new Signup3(" ");
    }

}
