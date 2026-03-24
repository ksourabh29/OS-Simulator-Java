import java.util.*;

public class Scheduler {

    // FCFS Scheduling
    public void fcfs(List<Process> list) {

        int time = 0;

        for (Process p : list) {

            time += p.burstTime;

            System.out.println(
                    "Process " + p.pid +
                    " completed at " + time
            );
        }
    }


    // SJF Scheduling
    public void sjf(List<Process> list) {

        // sort by burst time
        list.sort((a, b) -> a.burstTime - b.burstTime);

        int time = 0;

        for (Process p : list) {

            time += p.burstTime;

            System.out.println(
                    "Process " + p.pid +
                    " completed at " + time
            );
        }
    }
// Round Robin Scheduling
public void roundRobin(List<Process> list, int quantum) {

    Queue<Process> q = new LinkedList<>();

    for (Process p : list) {
        q.add(p);
    }

    int time = 0;

    Map<Integer, Integer> remaining = new HashMap<>();

    for (Process p : list) {
        remaining.put(p.pid, p.burstTime);
    }

    while (!q.isEmpty()) {

        Process p = q.poll();

        int rem = remaining.get(p.pid);

        if (rem > quantum) {

            time += quantum;
            remaining.put(p.pid, rem - quantum);

            q.add(p);

        } else {

            time += rem;
            remaining.put(p.pid, 0);

            System.out.println(
                    "Process " + p.pid +
                    " completed at " + time
            );
        }
    }
}
}