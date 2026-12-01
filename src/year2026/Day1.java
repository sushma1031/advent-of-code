package year2026;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Day1 {
    public long solvePart1(int[] ids) {
        int[] freq = new int[998];
        int k = 3;

        for(int id: ids) {
            freq[id]++;
        }

        // [num, freq]
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(k, (o1, o2) -> Integer.compare(o1[1], o2[1]));

        for(int i=0; i<freq.length; i++) {
            minHeap.add(new int[]{i, freq[i]});

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int ans = 1;
        for(int i=0; i<k; i++) {
            ans *= minHeap.poll()[0];
        }
        return ans;
    }

    public long solvePart2(int[] ids) {
        int[] freq = new int[998];
        int k = 3;

        for(int id: ids) {
            freq[id]++;
        }

        // [num, freq]
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(k, (o1, o2) -> Integer.compare(o2[1],
                o1[1]));

        for(int i=0; i<freq.length; i++) {
            if(freq[i] != 0) {
                maxHeap.add(new int[]{i, freq[i]});
            }

            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int ans = 1;
        for(int i=0; i<k; i++) {
            ans *= maxHeap.poll()[0];
        }
        return ans;
    }

    public static void main(String[] args) {
        Day1 obj = new Day1();
        int[] ids = new int[1995];
        int i = 0;

        File file = new File("input.txt");

        try (Scanner fsc = new Scanner(file)) {
            while (fsc.hasNextLine()) {
                String line = fsc.nextLine();                
                if(line.isBlank()) continue;

                ids[i++] = Integer.parseInt(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        long ans1 = obj.solvePart1(ids);
        long ans2 = obj.solvePart2(ids);

        System.out.println(ans1);
        System.out.println(ans2);
    }
}