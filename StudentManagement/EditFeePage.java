import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class EditFeePage extends JFrame implements ActionListener {

    JTextField sem, btech, bca, bba, bsc;
    JButton update, delete;

    EditFeePage() {

        setTitle("Edit Fee Structure");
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

        update = new JButton("Update");
        delete = new JButton("Delete");

        update.setBounds(70,290,100,30);
        delete.setBounds(200,290,100,30);

        add(update); add(delete);

        update.addActionListener(this);
        delete.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == update) {
            updateFee();
        }
        else if(e.getSource() == delete) {
            deleteFee();
        }
    }

    // ---------------- UPDATE ----------------
    void updateFee() {
        try {
            File file = new File("fees.txt");
            ArrayList<String> list = new ArrayList<>();

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while((line = br.readLine()) != null) {

                String data[] = line.split(",");

                if(data[0].equalsIgnoreCase(sem.getText())) {
                    list.add(
                        sem.getText()+","+
                        btech.getText()+","+
                        bca.getText()+","+
                        bba.getText()+","+
                        bsc.getText()
                    );
                } else {
                    list.add(line);
                }
            }
            br.close();

            FileWriter fw = new FileWriter(file);
            for(String s : list) {
                fw.write(s + "\n");
            }
            fw.close();

            JOptionPane.showMessageDialog(this,"Fee Updated");

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    // ---------------- DELETE ----------------
    void deleteFee() {
        try {
            File file = new File("fees.txt");
            ArrayList<String> list = new ArrayList<>();

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while((line = br.readLine()) != null) {

                if(!line.startsWith(sem.getText()+",")) {
                    list.add(line);
                }
            }
            br.close();

            FileWriter fw = new FileWriter(file);
            for(String s : list) {
                fw.write(s + "\n");
            }
            fw.close();

            JOptionPane.showMessageDialog(this,"Fee Deleted");

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}