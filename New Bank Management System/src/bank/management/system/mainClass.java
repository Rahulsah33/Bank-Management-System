package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class mainClass extends JFrame implements ActionListener {

    JButton button1 , button2 , button3 , button4 , button5 , button6 , button7 ;

    String pin;

    mainClass(String pin){
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550 , 830 , Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0 , 0 , 1550, 830);
        add(l3);

        JLabel label1 = new JLabel("Please Select Your Transaction");
        label1.setBounds(430 , 180 , 700 , 35);
        label1.setForeground(Color.white);
        label1.setFont(new Font("System" , Font.BOLD , 28));
        l3.add(label1);

        button1 = new JButton("DEPOSIT");
        button1.setForeground(Color.white);
        button1.setBackground(new Color(65 , 125 , 128));
        button1.setBounds(410 , 270 , 150 , 35);
        button1.addActionListener(this);
        l3.add(button1);


        button2 = new JButton("WITHDRAWL");
        button2.setForeground(Color.white);
        button2.setBackground(new Color(65 , 125 , 128));
        button2.setBounds(700 , 270 , 150 , 35);
        button2.addActionListener(this);
        l3.add(button2);


        button3 = new JButton("FAST CASH");
        button3.setForeground(Color.white);
        button3.setBackground(new Color(65 , 125 , 128));
        button3.setBounds(410 , 315 , 150 , 35);
        button3.addActionListener(this);
        l3.add(button3);


        button4 = new JButton("MINI STATEMENTS");
        button4.setForeground(Color.white);
        button4.setBackground(new Color(65 , 125 , 128));
        button4.setBounds(700 , 315 , 150 , 35);
        button4.addActionListener(this);
        l3.add(button4);


        button5 = new JButton("PIN CHANGE");
        button5.setForeground(Color.white);
        button5.setBackground(new Color(65 , 125 , 128));
        button5.setBounds(410 , 360 , 150 , 35);
        button5.addActionListener(this);
        l3.add(button5);


        button6 = new JButton("BALANCE INQUIRY");
        button6.setForeground(Color.white);
        button6.setBackground(new Color(65 , 125 , 128));
        button6.setBounds(700 , 360 , 150 , 35);
        button6.addActionListener(this);
        l3.add(button6);


        button7 = new JButton("EXIT");
        button7.setForeground(Color.white);
        button7.setBackground(new Color(65 , 125 , 128));
        button7.setBounds(700 , 406 , 150 , 35);
        button7.addActionListener(this);
        l3.add(button7);



        setLayout(null);
        setSize(1550 , 1080);
        setLocation(0 , 0);
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        try{

            if (e.getSource()==button1) {
                new Deposit(pin);
                setVisible(false);

            } else if (e.getSource()==button7) {
                System.exit(0);

            } else if (e.getSource() == button2) {
                new Withdrawl(pin);
                setVisible(false);

            } else if (e.getSource()==button6) {
                new BalanceEnquiry(pin);
                setVisible(false);
                
            } else if (e.getSource()==button3) {
                new FastCash(pin);
                setVisible(false);
                
            } else if (e.getSource()==button5) {
                new PinClass(pin);
                setVisible(false);
            } else if (e.getSource()==button4) {
                new MiniStatement(pin);

            }

        }
        catch (Exception E){
            E.printStackTrace();

        }

    }

    public static void main(String args[]) {
        new mainClass("");


    }
}
