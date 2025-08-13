package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class MiniStatement extends JFrame implements ActionListener {

    String pin;
    JButton button;
    JTextArea statementArea;

    MiniStatement(String pin) {
        this.pin = pin;

        getContentPane().setBackground(new Color(119, 211, 241));
        setSize(500, 600);
        setLocation(100, 50);
        setLayout(null);

        JLabel label2 = new JLabel("STATEMENTS");
        label2.setFont(new Font("System", Font.BOLD, 18));
        label2.setBounds(180, 20, 200, 20);
        add(label2);

        JLabel label3 = new JLabel();
        label3.setBounds(20, 60, 400, 20);
        add(label3);

        statementArea = new JTextArea();
        statementArea.setEditable(false);
        statementArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        statementArea.setBackground(Color.BLACK);
        statementArea.setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(statementArea);
        scrollPane.setBounds(20, 100, 450, 400);
        add(scrollPane);

        JLabel label4 = new JLabel();
        label4.setFont(new Font("System", Font.BOLD, 14));
        label4.setBounds(20, 470, 300, 20);
        add(label4);

        try {
            Conn c = new Conn();
            ResultSet rs = c.statement.executeQuery("SELECT * FROM login WHERE pin = '" + pin + "'");
            while (rs.next()) {
                label3.setText("Card Number: " + rs.getString("card_number").substring(0, 4) + "XXXXXXXX" +
                        rs.getString("card_number").substring(12));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            int balance = 0;
            Conn c = new Conn();
            ResultSet rs = c.statement.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
            while (rs.next()) {
                statementArea.append(rs.getString("date") + "   " +
                        rs.getString("type") + "   " +
                        rs.getString("amount") + "\n");

                if (rs.getString("type").equalsIgnoreCase("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount").replace(",", ""));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount").replace(",", ""));
                }
            }
            label4.setText("Your Balance is Rs " + balance);
        } catch (Exception e) {
            e.printStackTrace();
        }

        button = new JButton("Exit");
        button.setBounds(370, 500, 100, 30);
        button.addActionListener(this);
        button.setBackground(Color.black);
        button.setForeground(Color.white);
        add(button);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String args[]) {
        new MiniStatement("1234"); // test pin
    }
}