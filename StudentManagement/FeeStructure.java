import javax.swing.*;
import java.io.*;
import java.util.*;

public class FeeStructure extends JFrame {

    FeeStructure() {

        setTitle("Fee Structure");
        setSize(600,400);

        String column[] = {"Semester","BTech","BCA","BBA","BSc"};

        ArrayList<String[]> list = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("fees.txt"));
            String line;

            while((line = br.readLine()) != null) {
                list.add(line.split(","));
            }

            br.close();

        } catch(Exception e) {
            e.printStackTrace();
        }

        String data[][] = new String[list.size()][5];

        for(int i=0;i<list.size();i++) {
            data[i] = list.get(i);
        }

        JTable table = new JTable(data, column);
        add(new JScrollPane(table));

        setVisible(true);
    }
}