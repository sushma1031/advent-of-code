package year2026;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day2 {

    public long solvePart1(char[] input) {
        long steps = 0;
        int curr, prev = 0;

        for(int i=0; i<input.length; i++) {
            curr = waypointIdx(input[i]);
            steps += (curr > prev) ? curr - prev : 6 - prev + curr;
            prev = curr;
        }

        return steps;
    }

    public long solvePart2(char[] input) {
        int[] freq = new int[6];

        for(char c: input) {
            freq[waypointIdx(c)]++;
        }

        int steps;
        int curr;
        int n = 0;

        // first move
        if(freq[0] > 0) {
            steps = freq[0] * 6;
            curr = 0;
            freq[0] = 0;
        } else {
            int i = 5;
            while(i > 0 && freq[i] == 0) {
                i--;
            }
            curr = i;
            steps = i + (freq[i] - 1) * 6;
            freq[i] = 0;
        }

        for(int i=0; i<6; i++) {
            if(freq[i] != 0) {
                steps += (freq[i] - 1) * 6;
                n++;
            }
        }

        int max;
        int next = 0;
        int step;
        while(n > 0) {
            max = 0;
            for(int i=0; i<6; i++) {
                if(i != curr && freq[i] != 0) {
                    step = (i > curr) ? (i - curr) : (6 - curr + i);
                    if(step > max) {
                        max = step;
                        next = i;
                    }
                }
            }
            steps += max;
            curr = next;
            freq[next] = 0;
            n--;
        }

        return steps;
    }

    private int waypointIdx(char c) {
        return switch (c) {
            case 'r' -> 0;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5;
            default -> -1;
        };

    }

    public static void main(String[] args) {
        Day2 obj = new Day2();
        String line = "";

        File file = new File("input.txt");

        try (Scanner fsc = new Scanner(file)) {
            while (fsc.hasNextLine()) {
                line = fsc.nextLine();
                if(line.isBlank()) continue;
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        char[] input = line.toCharArray();
        long ans1 = obj.solvePart1(input);
        long ans2 = obj.solvePart2(input);

        System.out.println(ans1);
        System.out.println(ans2);
    }
}