import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class TeacherPage extends JFrame implements ActionListener {

    JTextField id, name, course;
    JButton add, update, delete;

    TeacherPage() {

        setTitle("Teacher Panel");
        setSize(400,350);
        setLayout(null);

        add(new JLabel("ID")).setBounds(50,50,100,30);
        add(new JLabel("Name")).setBounds(50,100,100,30);
        add(new JLabel("Course")).setBounds(50,150,100,30);

        id = new JTextField(); id.setBounds(150,50,150,30);
        name = new JTextField(); name.setBounds(150,100,150,30);
        course = new JTextField(); course.setBounds(150,150,150,30);

        add(id); add(name); add(course);

        add = new JButton("Add");
        update = new JButton("Update");
        delete = new JButton("Delete");

        add.setBounds(30,220,90,30);
        update.setBounds(140,220,90,30);
        delete.setBounds(250,220,90,30);

        add(add); add(update); add(delete);

        add.addActionListener(this);
        update.addActionListener(this);
        delete.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == add) addStudent();
        else if(e.getSource() == update) updateStudent();
        else deleteStudent();
    }

    void addStudent() {
        try {
            FileWriter fw = new FileWriter("students.txt", true);
            fw.write(id.getText()+","+name.getText()+","+course.getText()+"\n");
            fw.close();
            JOptionPane.showMessageDialog(this,"Added");
        } catch(Exception e) {}
    }

    void deleteStudent() {
        try {
            File file = new File("students.txt");
            ArrayList<String> list = new ArrayList<>();

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while((line = br.readLine()) != null) {
                if(!line.startsWith(id.getText()+",")) list.add(line);
            }
            br.close();

            FileWriter fw = new FileWriter(file);
            for(String s : list) fw.write(s+"\n");
            fw.close();

            JOptionPane.showMessageDialog(this,"Deleted");

        } catch(Exception e) {}
    }

    void updateStudent() {
        try {
            File file = new File("students.txt");
            ArrayList<String> list = new ArrayList<>();

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while((line = br.readLine()) != null) {
                String d[] = line.split(",");
                if(d[0].equals(id.getText()))
                    list.add(id.getText()+","+name.getText()+","+course.getText());
                else list.add(line);
            }
            br.close();

            FileWriter fw = new FileWriter(file);
            for(String s : list) fw.write(s+"\n");
            fw.close();

            JOptionPane.showMessageDialog(this,"Updated");

        } catch(Exception e) {}
    }
}