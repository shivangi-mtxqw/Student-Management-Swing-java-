import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class AddFeePage extends JFrame implements ActionListener {

    JTextField sem, btech, bca, bba, bsc;
    JButton save;

    AddFeePage() {

        setTitle("Add Fee");
        setSize(400,400);
        setLayout(null);

        add(new JLabel("Semester")).setBounds(50,30,100,30);
        add(new JLabel("BTech")).setBounds(50,80,100,30);
        add(new JLabel("BCA")).setBounds(50,130,100,30);
        add(new JLabel("BBA")).setBounds(50,180,100,30);
        add(new JLabel("BSc")).setBounds(50,230,100,30);

        sem = new JTextField(); sem.setBounds(150,30,150,30);
        btech = new JTextField(); btech.setBounds(150,80,150,30);
        bca = new JTextField(); bca.setBounds(150,130,150,30);
        bba = new JTextField(); bba.setBounds(150,180,150,30);
        bsc = new JTextField(); bsc.setBounds(150,230,150,30);

        add(sem); add(btech); add(bca); add(bba); add(bsc);

        save = new JButton("Save");
        save.setBounds(120,290,120,30);
        add(save);

        save.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            FileWriter fw = new FileWriter("fees.txt", true);

            fw.write(sem.getText()+","+btech.getText()+","+bca.getText()+","+bba.getText()+","+bsc.getText()+"\n");

            fw.close();

            JOptionPane.showMessageDialog(this,"Fee Added");

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}