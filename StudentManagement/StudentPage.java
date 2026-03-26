import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class StudentPage extends JFrame implements ActionListener {

    JTextField id;
    JTextArea area;
    JButton search;

    StudentPage() {

        setTitle("Student Panel");
        setSize(400,350);
        setLayout(null);

        add(new JLabel("Enter ID")).setBounds(50,50,100,30);

        id = new JTextField();
        id.setBounds(150,50,150,30);
        add(id);

        search = new JButton("Search");
        search.setBounds(120,100,120,30);
        add(search);

        area = new JTextArea();
        area.setBounds(50,150,300,150);
        add(area);

        search.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            BufferedReader br = new BufferedReader(new FileReader("students.txt"));
            String line;
            boolean found = false;

            while((line = br.readLine()) != null) {

                String data[] = line.split(",");

                if(data[0].equals(id.getText())) {
                    area.setText("ID: "+data[0]+"\nName: "+data[1]+"\nCourse: "+data[2]);
                    found = true;
                    break;
                }
            }

            if(!found) area.setText("Not Found");

            br.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}