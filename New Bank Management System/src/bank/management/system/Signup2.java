package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame implements ActionListener {

    // Globally Declared:

    JComboBox<String> comboBox1, comboBox2 ,comboBox3 , comboBox4 , comboBox5;

    JTextField textPan , textAadhar;

    JRadioButton r1, r2, e1,e2;

    JButton next;

    String formno ;

    Signup2(String formno) {

        super("APPLICATION FORM:");

        this.formno = formno;

        // Set layout first
        setLayout(null);

        // Bank logo

        ImageIcon img1 = new ImageIcon(ClassLoader.getSystemResource("Icon/bank.png"));
        Image i = img1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i);
        JLabel image = new JLabel(i2);
        image.setBounds(150, 5, 100, 100);
        add(image);

        // Page header

        JLabel l1 = new JLabel("Page 2:-");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(300, 30, 600, 40);
        add(l1);

        JLabel l2 = new JLabel("Additional Details");
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        l2.setBounds(300, 60, 600, 40);
        add(l2);

        // Religion Label (l3) + ComboBox 1

        JLabel l3 = new JLabel("Religion:");
        l3.setFont(new Font("Raleway", Font.BOLD, 18));
        l3.setBounds(100, 120, 100, 30);
        add(l3);

        String[] religions = {
                "Christianity", "Islam", "Hinduism", "Buddhism", "Sikhism", "Judaism",
                "Others"
        };

        comboBox1 = new JComboBox<>(religions);
        comboBox1.setBackground(Color.white);
        comboBox1.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox1.setBounds(350, 120, 320, 30);
        add(comboBox1);

        // Category Label (l4) + ComboBox 2:

        JLabel l4 = new JLabel("Category:");
        l4.setFont(new Font("Raleway", Font.BOLD, 18));
        l4.setBounds(100, 170, 100, 30);
        add(l4);

        String[] category = {
                "General", "OBC", "SC", "ST", "Others"
        };

        comboBox2 = new JComboBox<>(category);
        comboBox2.setBackground(Color.white);
        comboBox2.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox2.setBounds(350, 170, 320, 30);
        add(comboBox2);



        // Income Label (l5)+ ComboBox 3:

        JLabel l5 = new JLabel("Income:");
        l5.setFont(new Font("Raleway", Font.BOLD, 18));
        l5.setBounds(100, 220, 100, 30);
        add(l5);

        String[] income = {
                "Null",
                "below 50,000",
                "above 50,000",
                "below 1 Lac",
                "above 1 Lac"
        };

        comboBox3 = new JComboBox<>(income);
        comboBox3.setBackground(Color.white);
        comboBox3.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox3.setBounds(350, 220, 320, 30);
        add(comboBox3);



        // Qualification Label (l6) + ComboBox 4:

        JLabel l6 =new JLabel("Qualification:");
        l6.setFont(new Font("Raleway", Font.BOLD, 18));
        l6.setBounds(100, 270, 150, 30);
        add(l6);

        String[] qualification = {
                "Non-Graduate",
                "Graduate",
                "Post-Graduate",
                "Doctorate (PhD)",
                "Diploma",
                "Higher Secondary (12th)",
                "Secondary (10th)",
                "Other"
        };


        comboBox4 = new JComboBox<>(qualification);
        comboBox4.setBackground(Color.white);
        comboBox4.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox4.setBounds(350, 270, 320, 30);
        add(comboBox4);



        // Occupation Label (l7) + ComboBox 5:

        JLabel l7 =new JLabel("Occupation:");
        l7.setFont(new Font("Raleway", Font.BOLD, 18));
        l7.setBounds(100, 320, 150, 30);
        add(l7);

        String[] occupation = {
                "Salaried (Private Sector)",
                "Salaried (Government Sector)",
                "Self-Employed",
                "Business",
                "Student",
                "Retired",
                "Unemployed",
                "Homemaker",
                "Farmer",
                "Daily Wage Worker",
                "Freelancer",
                "Consultant",
                "Teacher / Professor",
                "Doctor / Healthcare Professional",
                "Engineer",
                "Lawyer / Legal Professional",
                "Armed Forces / Police",
                "Technician / Skilled Worker",
                "Other"
        };

        comboBox5 = new JComboBox<>(occupation);
        comboBox5.setBackground(Color.white);
        comboBox5.setFont(new Font("Raleway", Font.BOLD, 14));
        comboBox5.setBounds(350, 320, 320, 30);
        add(comboBox5);


        // PAN Number (l8) + Text field

        JLabel l8 =new JLabel("PAN Number:");
        l8.setFont(new Font("Raleway", Font.BOLD, 18));
        l8.setBounds(100, 370, 150, 30);
        add(l8);

        textPan = new JTextField();
        textPan.setFont(new Font("Raleway", Font.BOLD, 15));
        textPan.setBounds(350, 370, 320, 30);
        add(textPan);


        // Aadhar Number (l9) + Text Field

        JLabel l9 =new JLabel("Aadhar Number:");
        l9.setFont(new Font("Raleway", Font.BOLD, 18));
        l9.setBounds(100, 420, 150, 30);
        add(l9);

        textAadhar = new JTextField();
        textAadhar.setFont(new Font("Raleway", Font.BOLD, 15));
        textAadhar.setBounds(350, 420, 320, 30);
        add(textAadhar);

        //Senior Citizen
        JLabel l10 =new JLabel("Senior Citizen: ");
        l10.setFont(new Font("Raleway", Font.BOLD, 18));
        l10.setBounds(100, 470, 180, 30);
        add(l10);

        r1 = new JRadioButton("Yes");
        r1.setFont(new Font("Raleway" , Font.BOLD, 14));
        r1.setBounds(350 ,470 , 100 ,30);
        r1.setBackground(new Color(37,150,190));
        add(r1);

        r2 = new JRadioButton("No");
        r2.setFont(new Font("Raleway" , Font.BOLD, 14));
        r2.setBounds(460 ,470 , 100 ,30);
        r2.setBackground(new Color(37,150,190));
        add(r2);

        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(r1);
        buttonGroup1.add(r2);


        // Existing Account
        JLabel l11 =new JLabel("Existing Account: ");
        l11.setFont(new Font("Raleway", Font.BOLD, 18));
        l11.setBounds(100, 520, 180, 30);
        add(l11);

        e1 = new JRadioButton("Yes");
        e1.setFont(new Font("Raleway" , Font.BOLD, 14));
        e1.setBounds(350 ,520 , 100 ,30);
        e1.setBackground(new Color(37,150,190));
        add(e1);

        e2 = new JRadioButton("No");
        e2.setFont(new Font("Raleway" , Font.BOLD, 14));
        e2.setBounds(460 ,520, 100 ,30);
        e2.setBackground(new Color(37,150,190));
        add(e2);

        ButtonGroup buttonGroup2 = new ButtonGroup();
        buttonGroup2.add(e1);
        buttonGroup2.add(e2);


        // Form Number:
        JLabel l12 =new JLabel("Form No: ");
        l12.setFont(new Font("Raleway", Font.BOLD, 14));
        l12.setBounds(680, 10, 150, 30);
        add(l12);

        JLabel l13 =new JLabel(formno);
        l13.setFont(new Font("Raleway", Font.BOLD, 14));
        l13.setBounds(750, 10, 100, 30);
        add(l13);

        // Next Button
        next = new JButton("Next");
        next.setFont(new Font("Raleway" ,Font.BOLD, 14));
        next.setBackground(Color.CYAN);
        next.setForeground(Color.BLACK);
        next.setBounds(570 , 640 , 100 , 30);
        next.addActionListener(this);
        add(next);


        // Frame settings

        setSize(850, 750);
        setLocation(450, 80);
        getContentPane().setBackground(new Color(37, 150, 190));
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String religion = (String) comboBox1.getSelectedItem();
        String category = (String) comboBox2.getSelectedItem();
        String income = (String)  comboBox3.getSelectedItem();
        String qualification = (String)  comboBox4.getSelectedItem();
        String occupation = (String) comboBox5.getSelectedItem();

        String pan = (String) textPan.getText();
        String aadhar = (String) textAadhar.getText();

        String citizen = null;
         if((r1.isSelected())) {
             citizen = "Yes";

         } else if (r2.isSelected()) {
             citizen = "No";
         }



        String existingAcc = null;
        if((e1.isSelected())) {
            existingAcc = "Yes";

        } else if (e2.isSelected()) {
            existingAcc = "No";
        }

        try {

            if(textPan.getText().equals("") || textAadhar.getText().equals("")){
                JOptionPane.showMessageDialog(null ,"Fill all the fields");
            }
            else {
                Conn c1 = new Conn();
                String q = "insert into Signuptwo values('" + formno+"' , '  " +religion+"' , ' "+category+"' , '"+income+"' , '"+qualification+"' , '" + occupation+"' , '"+ pan+"', '"+aadhar+"' , '"+citizen+"' , '"+existingAcc+"')";
                c1.statement.executeUpdate(q);
                new Signup3(formno);
                setVisible(false);
            }

        }
        catch (Exception E) {
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Signup2("");
    }
}
