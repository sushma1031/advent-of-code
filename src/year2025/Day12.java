package year2025;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Day12 {
    public long solvePart1(char[][][] shapes, int[][] regionDim, int[][] regionPlans) {
        int N = regionPlans.length;
        int MAX_SHAPE_AREA = 9;
        int ans = 0;
        // create blank regions
        // boolean[][][] regions = new boolean[N][][];
        // for(int i=0; i<N; i++) {
        //     regions[i] = new boolean[regionDim[i][0]][regionDim[i][0]];
        // }
        int totalArea = 0, regionArea;
        for(int i=0; i<N; i++) {
            regionArea = regionDim[i][0] * regionDim[i][1];

            boolean fits = true;
            totalArea = 0;
            for(int j=0; j<regionPlans[i].length; j++) {
                totalArea += regionPlans[i][j] * MAX_SHAPE_AREA;
                if(totalArea > regionArea) {
                    fits = false;
                    break;
                }
            }
            if(fits) ans++;
        }

        return ans;
    }

    public long solvePart2() {
        return 0;
    }

    public static void main(String[] args) {
        Day12 obj = new Day12();

        File file = new File("input.txt");
        char[][][] shapes;
        int[][] regionDim;
        int[][] regionPlans;

        List<char[][]> shapesList = new ArrayList<>();
        List<int[]> regionDimList = new ArrayList<>();
        List<int[]> regionPlanList = new ArrayList<>();

        try (Scanner fsc = new Scanner(file)) {
            while (fsc.hasNextLine()) {
                String line = fsc.nextLine();                
                if(line.strip().length() == 0) continue;

                line = line.strip();

                if(line.charAt(1) == ':') {
                    char[][] temp = new char[3][];

                    for(int i=0; i<3; i++) {
                        String shapeLine = fsc.nextLine().strip();
                        temp[i] = shapeLine.toCharArray();
                    }

                    shapesList.add(temp);
                } else {
                    String[] components = line.split(":");
                    
                    int[] dimensions = Arrays.stream(components[0].split("x"))
                               .mapToInt(Integer::parseInt)
                               .toArray();
                    regionDimList.add(dimensions);

                    components[1] = components[1].strip();
                    int[] plan = Arrays.stream(components[1].split(" "))
                               .mapToInt(Integer::parseInt)
                               .toArray();
                    regionPlanList.add(plan);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            System.exit(1);
        }
        
        shapes = shapesList.toArray(new char[0][][]);
        regionDim = regionDimList.toArray(new int[0][]);
        regionPlans = regionPlanList.toArray(new int[0][]);

        long ans1 = obj.solvePart1(shapes, regionDim, regionPlans);
        long ans2 = obj.solvePart2();

        System.out.println(ans1);
        System.out.println(ans2);
    }
}