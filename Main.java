import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Scheduler s = new Scheduler();
        MemoryManager mm = new MemoryManager();
        FileSystemSim fs = new FileSystemSim();

        List<Process> list = new ArrayList<>();

        list.add(new Process(1, 5, 0));
        list.add(new Process(2, 3, 1));
        list.add(new Process(3, 2, 2));

        int blockSize[] = {100, 500, 200, 300, 600};
        int processSize[] = {212, 417, 112, 426};

        while (true) {

            System.out.println("\n---- OS Simulator ----");
            System.out.println("1. FCFS");
            System.out.println("2. SJF");
            System.out.println("3. Round Robin");
            System.out.println("4. Memory First Fit");
            System.out.println("5. Memory Best Fit");
            System.out.println("6. File System");
            System.out.println("7. Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    s.fcfs(list);
                    break;

                case 2:
                    s.sjf(list);
                    break;

                case 3:
                    s.roundRobin(list, 2);
                    break;

                case 4:
                    mm.firstFit(blockSize, processSize);
                    break;

                case 5:
                    mm.bestFit(blockSize, processSize);
                    break;

                case 6:
                    fs.createFile("a.txt");
                    fs.createFile("b.txt");
                    fs.showFiles();
                    fs.deleteFile("a.txt");
                    fs.showFiles();
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}