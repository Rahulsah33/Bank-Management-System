package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {

    JRadioButton button1, button2 , m1 , m2, m3; // For Buttons

    JButton next;

    JTextField textName, textFatherName , textEmail, textAddress , textCity , textPinCode, textState;

    JDateChooser dateChooser;

    // Generating Random Number
    Random ran = new Random();
    long first4 = (ran.nextLong() % 9000L) + 1000L;
    String first = "" + Math.abs(first4);

    Signup() {
        super("Application Form");

        // Set layout first
        setLayout(null);

        // 1st image: Bank Logo
        ImageIcon img1 = new ImageIcon(ClassLoader.getSystemResource("Icon/bank.png"));
        Image i = img1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i);
        JLabel image = new JLabel(i2);
        image.setBounds(25, 10, 100, 100);
        add(image);

        // Application Number Heading
        JLabel label1 = new JLabel("APPLICATION FORM NO:" + first);
        label1.setBounds(160, 20, 600, 40);
        label1.setFont(new Font("Raleway", Font.BOLD, 38));
        add(label1);

        JLabel label2 = new JLabel("Page 1");
        label2.setFont(new Font("Raleway", Font.BOLD, 22));
        label2.setBounds(330, 70, 600, 30);
        add(label2);

        // for personal Details
        JLabel label3 = new JLabel("Personal Details");
        label3.setFont(new Font("Raleway", Font.BOLD, 22));
        label3.setBounds(290, 90, 600, 30);
        add(label3);

        JLabel labelName = new JLabel("Name: ");
        labelName.setFont(new Font("Raleway", Font.BOLD, 20));
        labelName.setBounds(100, 190, 100, 30);
        add(labelName);

        textName = new JTextField();
        textName.setFont(new Font("Raleway", Font.BOLD, 14));
        textName.setBounds(300, 190, 400, 30);
        add(textName);

        // Father Name
        JLabel labelFatherName = new JLabel("Father's Name: ");
        labelFatherName.setFont(new Font("Raleway", Font.BOLD, 20));
        labelFatherName.setBounds(100, 240, 200, 30);
        add(labelFatherName);

        textFatherName = new JTextField();
        textFatherName.setFont(new Font("Raleway", Font.BOLD, 14));
        textFatherName.setBounds(300, 240, 400, 30);
        add(textFatherName);


         // Date of Birth
        JLabel DOB = new JLabel("Date of Birth");
        DOB.setFont(new Font("Raleway", Font.BOLD, 20));
        DOB.setBounds(100, 290, 200, 30);
        add(DOB);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105, 105, 105));
        dateChooser.setBounds(300, 290, 400, 30);
        add(dateChooser);

         // Gender
        JLabel labelGender = new JLabel("Gender");
        labelGender.setFont(new Font("Raleway", Font.BOLD, 20));
        labelGender.setBounds(100, 340, 200, 30);
        add(labelGender);

        // For Gender Buttons
        button1 = new JRadioButton("Male");
        button1.setFont(new Font("Raleway", Font.BOLD, 14));
        button1.setBackground(new Color(222, 255, 228));
        button1.setBounds(300, 340, 60, 30);
        add(button1);

        button2 = new JRadioButton("Female");
        button2.setFont(new Font("Raleway", Font.BOLD, 14));
        button2.setBackground(new Color(222, 255, 228));
        button2.setBounds(450, 340, 90, 30);
        add(button2);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(button1);
        buttonGroup.add(button2);

        // For Email
        JLabel labelEmail = new JLabel("Email Address:");
        labelEmail.setFont(new Font("Raleway", Font.BOLD, 20));
        labelEmail.setBounds(100, 390, 200,30);
        add(labelEmail);

        textEmail = new JTextField();
        textEmail.setFont(new Font("Raleway", Font.BOLD, 14));
        textEmail.setBounds(300,390,400,30);
        add(textEmail);


        // For Marital Status
        JLabel labelmaritalstatus = new JLabel("Marital Status:");
        labelmaritalstatus.setFont(new Font("Raleway", Font.BOLD, 20));
        labelmaritalstatus.setBounds(100, 440, 200,30);
        add(labelmaritalstatus);

        // Marital Status Button
        m1 = new JRadioButton("Married");
        m1.setBackground(new Color(222, 255, 228));
        m1.setFont(new Font("Raleway" , Font.BOLD, 14));
        m1.setBounds(300 , 440, 100, 30);
        add(m1);

        m2 = new JRadioButton("UnMarried");
        m2.setFont(new Font("Raleway" , Font.BOLD, 14));
        m2.setBackground(new Color(222, 255, 228));
        m2.setBounds(450 , 440, 100, 30);
        add(m2);

        m3 = new JRadioButton("Others");
        m3.setFont(new Font("Raleway" , Font.BOLD, 14));
        m3.setBackground(new Color(222, 255, 228));
        m3.setBounds(635 , 440, 100, 30);
        add(m3);

        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(m1);
        buttonGroup1.add(m2);
        buttonGroup1.add(m3);


        

        // For Address
        JLabel labelAddress = new JLabel("Address:");
        labelAddress.setFont(new Font("Raleway" , Font.BOLD, 20));
        labelAddress.setBounds(100, 490, 200, 30);
        add(labelAddress);

        textAddress = new JTextField();
        textAddress.setFont(new Font("Raleway" , Font.BOLD, 14));
        textAddress.setBounds(300, 490, 400, 30);
        add(textAddress);

        // For City
        JLabel labelCity = new JLabel("City:");
        labelCity.setFont(new Font("Raleway" , Font.BOLD , 20));
        labelCity.setBounds(100, 540, 200, 30);
        add(labelCity);

        textCity = new JTextField();
        textCity.setFont(new Font("Raleway" , Font.BOLD, 14));
        textCity.setBounds(300, 540, 400 , 30);
        add(textCity);


        // For Pin Code
        JLabel labelPin = new JLabel("Pin Code:");
        labelPin.setFont(new Font("Raleway" , Font.BOLD , 20));
        labelPin.setBounds(100, 590, 200, 30);
        add(labelPin);

        textPinCode = new JTextField();
        textPinCode.setFont(new Font("Raleway" , Font.BOLD, 14));
        textPinCode.setBounds(300, 590, 400 , 30);
        add(textPinCode);

        // For State
        JLabel labelState = new JLabel("State:");
        labelState.setFont(new Font("Raleway" , Font.BOLD , 20));
        labelState.setBounds(100, 640, 200, 30);
        add(labelState);

        textState = new JTextField();
        textState.setFont(new Font("Raleway" , Font.BOLD, 14));
        textState.setBounds(300, 640, 400 , 30);
        add(textState);

        next = new JButton("Next");
        next.setFont(new Font("Raleway" , Font.BOLD, 14));
        next.setBackground(Color.BLUE);
        next.setForeground(Color.WHITE);
        next.setBounds(620,710,80,30);
        next.addActionListener(this);
        add(next);


        // Background color
        getContentPane().setBackground(new Color(222, 255, 228));

        // Window settings
        setSize(850, 800);
        setLocation(360, 40);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String formno = first;
        String name = textName.getText();
        String fname = textFatherName.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if(button1.isSelected()) {
            gender = "male";
            
        } else if (button2.isSelected()) {
            gender = "Female";
        }


        String email = textEmail.getText();

        String marital = null;

        if(m1.isSelected()){
            marital = "Married";

        } else if (m2.isSelected()) {
            marital = "UnMarried";

        } else if (m3.isSelected()) {
            marital = "Others";

        }


         // Getting all Data

        String address = textAddress.getText();
        String City = textCity.getText();
        String pincode = textPinCode.getText();
        String state = textState.getText();

        try{
            if(textName.getText().equals("")){
                JOptionPane.showMessageDialog(null ,"Fill all the fields:");
            }else {
                Conn con1 = new Conn();
                String q = "insert into signup values('"+formno+"', '"+name+"', '"+fname+"' , '"+dob+"' , '"+gender+"' , '"+email+"' , '"+marital+"' , '"+address+"' , '"+City+"' , '"+pincode+"', '"+state+"')";
                con1.statement.executeUpdate(q);
                new Signup2(formno);
                setVisible(false);

            }

        }
        catch (Exception E){
            E.printStackTrace();

        }
    }

    public static void main(String[] args) {
        new Signup(); // This launches the form
    }
}
