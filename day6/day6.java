import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

import java.util.HashSet;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;

class readFile {
	public static HashMap<Integer, ArrayList<Integer>> readInputFile(File f){
		HashMap<Integer, ArrayList<Integer>> res = new HashMap<>();

		if (f.canRead()) {
			try (Scanner reader = new Scanner(f)) {
				while (reader.hasNextLine()){
					String line = reader.nextLine().trim();
					if (line.isEmpty()) continue;

					String[] key_values = line.split("-");
					int key = Integer.parseInt(key_values[0]);
					String[] values = key_values[1].split(",");

					for (String v : values){
						int val = Integer.parseInt(v.trim());

						res.computeIfAbsent(key, k -> new ArrayList<>()).add(val);

						res.computeIfAbsent(val, k -> new ArrayList<>()).add(key);
					}
				}
			} catch (FileNotFoundException e){
				e.printStackTrace();
			}
		}
		return res;
	}
}

class ex1 {
	public static int[] find_corners(HashMap<Integer, ArrayList<Integer>> input){
		int[] corners = new int[4];
		int i = 0;
		for(int k: input.keySet())
			if (input.get(k).size() == 2){
				corners[i] = k;
				i++;
			}
		return corners;
	}

	public static HashSet<Integer> within(HashMap<Integer, ArrayList<Integer>> input, int start, int maxDist){
		HashSet<Integer> seen = new HashSet<>();
		ArrayList<Integer> frontier = new ArrayList<>();
		seen.add(start);
		frontier.add(start);

		for (int d = 0; d < maxDist; d++){
			ArrayList<Integer> next = new ArrayList<>();
			for (int p : frontier){
				for (int a : input.get(p)){
					if (seen.add(a)) next.add(a);
				}
			}
			frontier = next;
		}
		return seen;
	}

	public static int get_center(HashMap<Integer, ArrayList<Integer>> input){
		int points = input.size();
		int side_length = (int) Math.sqrt(points);
		int[] corners = find_corners(input);

		HashMap<Integer, Integer> count = new HashMap<>();
		for (int c : corners){
			for (int p : within(input, c, side_length - 1)){
				count.merge(p, 1, Integer::sum);
			}
		}

		for (var e : count.entrySet()){
			if (e.getValue() == 4) return e.getKey();
		}
		return -1;
	}
}

public class ex2{
	public static int find_corner(HashMap<Integer, ArrayList<Integer>> input){
		int corner;
		for(int k: input.keySet())
			if (input.get(k).size() == 2){
				return k;
			}
		return 0;
	}

	public static int[] build_line(HashMap<Integer, ArrayList<Integer>> input, int corner, int n){
		int[] res = new int[n];
		int prev = -1, cur = corner;

		for (int i = 0; i < n; i++){
			res[i] = cur;
			int next = -1;
			for (int p : input.get(cur)){
				if (p == prev) continue;
				if (i == 0 || input.get(p).size() <= 3){ next = p; break; }
			}
			prev = cur;
			cur = next;
		}
		return res;
	}

	public static int[][] build_matrix(HashMap<Integer, ArrayList<Integer>> input, int corner, int n){
		int[][] grid = new int[n][];
		grid[0] = build_line(input, corner, n);
		HashSet<Integer> placed = new HashSet<>();

		for (int x : grid[0]){
			placed.add(x);
		}

		for (int r = 1; r < n; r++){
			grid[r] = new int[n];
			for (int c = 0; c < n; c++){
				for (int v : input.get(grid[r-1][c])){
					if (!placed.contains(v)){
						grid[r][c] = v;
						placed.add(v);
						break;
					}
				}
			}
		}
		return grid;
	}

	public static int[] find(int[][] grid, int num, int n){
		for (int i = 0; i < n; i++)
			for (int j = 0; j < n; j++)
				if (grid[i][j] == num) return new int[]{j, i};
		return null;
	}

	static int[] rot90(int[] p){ 
		// x' = x cos(90) - y sin(90) <=> x' = -y
		// y' = x sin(90) + y cos(90) <=> y' = x
		return new int[]{ -p[1], p[0] };
	}

	static int[] mirror(int[] p){ 
		// x' = x cos(2*90) - y sin(2*90) <=> x' = -x
		// y' = x sin(2*90) + y cos(2*90) <=> y' = y
		return new int[]{ -p[0], p[1] };
	}
	
	static int[] sub(int[] a, int[] b){
		return new int[]{ a[0]-b[0], a[1]-b[1] };
	}

	static int[] add(int[] a, int[] b){
		return new int[]{ a[0]+b[0], a[1]+b[1] };
	}

	public static int[] get_coordinates(HashMap<Integer, ArrayList<Integer>> input, int target){
		int[] id1 = {47,30}, id2 = {29,59}, id3 = {56,35};

		int n = (int) Math.sqrt(input.size());
		int[][] grid = build_matrix(input, find_corner(input), n);

		int[] p1 = find(grid, 1, n);
		int[] p2 = find(grid, 2, n);
		int[] p3 = find(grid, 3, n);
		int[] px = find(grid, target, n);

		for (int m = 0; m < 2; m++){
			for (int k = 0; k < 4; k++){
				if (Arrays.equals(sub(p2, p1), sub(id2, id1)) &&
					Arrays.equals(sub(p3, p1), sub(id3, id1))) {
					int[] offset = sub(id1, p1);
					return add(px, offset);
				}
				p1 = rot90(p1); p2 = rot90(p2); p3 = rot90(p3); px = rot90(px);
			}
			p1 = mirror(p1); p2 = mirror(p2); p3 = mirror(p3); px = mirror(px);
		}
		return null;
	}
}

public class day6 {
	public static void main(String[] args) {
		File input = new File("input.txt");
		HashMap<Integer, ArrayList<Integer>> inputFile = readFile.readInputFile(input);
		System.out.println(ex1.get_center(inputFile)); // 603
		System.out.println(Arrays.toString(ex2.get_coordinates(inputFile, 2026))); // [27,45]
	}
}