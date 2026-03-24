import java.util.*;

public class MemoryManager {

    // First Fit Algorithm
    public void firstFit(int[] blockSize, int[] processSize) {

        int m = blockSize.length;
        int n = processSize.length;

        int allocation[] = new int[n];

        for (int i = 0; i < n; i++)
            allocation[i] = -1;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < m; j++) {

                if (blockSize[j] >= processSize[i]) {

                    allocation[i] = j;

                    blockSize[j] -= processSize[i];

                    break;
                }
            }
        }

        System.out.println("First Fit Allocation");

        for (int i = 0; i < n; i++) {

            System.out.print("Process " + (i + 1) + " -> ");

            if (allocation[i] != -1)
                System.out.println("Block " + (allocation[i] + 1));
            else
                System.out.println("Not Allocated");
        }
    }


    // Best Fit Algorithm
    public void bestFit(int[] blockSize, int[] processSize) {

        int m = blockSize.length;
        int n = processSize.length;

        int allocation[] = new int[n];

        for (int i = 0; i < n; i++) {
            allocation[i] = -1;
        }

        for (int i = 0; i < n; i++) {

            int bestIdx = -1;

            for (int j = 0; j < m; j++) {

                if (blockSize[j] >= processSize[i]) {

                    if (bestIdx == -1 || blockSize[j] < blockSize[bestIdx]) {
                        bestIdx = j;
                    }

                }
            }

            if (bestIdx != -1) {

                allocation[i] = bestIdx;
                blockSize[bestIdx] -= processSize[i];

            }
        }

        System.out.println("Best Fit Allocation");

        for (int i = 0; i < n; i++) {

            System.out.print("Process " + (i + 1) + " -> ");

            if (allocation[i] != -1)
                System.out.println("Block " + (allocation[i] + 1));
            else
                System.out.println("Not Allocated");
        }
    }

}