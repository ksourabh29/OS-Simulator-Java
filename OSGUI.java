import javax.swing.*;
import java.awt.*;
import java.util.*;

public class OSGUI {

    Scheduler s = new Scheduler();
    MemoryManager mm = new MemoryManager();
    FileSystemSim fs = new FileSystemSim();

    java.util.List<Process> list = new ArrayList<>();

    int blockSize[] = {100, 500, 200, 300, 600};
    int processSize[] = {212, 417, 112, 426};

    public OSGUI() {

        list.add(new Process(1, 5, 0));
        list.add(new Process(2, 3, 1));
        list.add(new Process(3, 2, 2));

        JFrame f = new JFrame("OS Simulator");

        JButton b1 = new JButton("FCFS");
        JButton b2 = new JButton("SJF");
        JButton b3 = new JButton("Round Robin");
        JButton b4 = new JButton("First Fit");
        JButton b5 = new JButton("Best Fit");
        JButton b6 = new JButton("File System");

        f.setLayout(new GridLayout(6,1));

        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(b4);
        f.add(b5);
        f.add(b6);

        b1.addActionListener(e -> s.fcfs(list));
        b2.addActionListener(e -> s.sjf(list));
        b3.addActionListener(e -> s.roundRobin(list,2));
        b4.addActionListener(e -> mm.firstFit(blockSize, processSize));
        b5.addActionListener(e -> mm.bestFit(blockSize, processSize));

        b6.addActionListener(e -> {
            fs.createFile("a.txt");
            fs.createFile("b.txt");
            fs.showFiles();
        });

        f.setSize(300,300);
        f.setVisible(true);
    }

    public static void main(String[] args) {
        new OSGUI();
    }
}