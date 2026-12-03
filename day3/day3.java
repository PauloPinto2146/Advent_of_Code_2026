import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;

class readFile {
	public static int get_input_length(File f){
		int lines = 0;
		if (f.canRead()) {
			try {
				Scanner reader = new Scanner(f);
				while (reader.hasNextLine()){
					reader.nextLine();
					lines++;
				}
			} catch (FileNotFoundException e){
				e.printStackTrace();
			}
		}
		return lines;
	}
	public static char[][] readInputFile (File f) {
		int lines = get_input_length(f);
		char[][] data = new char[lines][lines];

		int xline = 0;
		int yline = 0;

		if (f.canRead()) {
			try{
				Scanner reader = new Scanner(f);
				while (reader.hasNextLine()){
					String line = reader.nextLine();
					for (char c: line.toCharArray()){
						data[xline][yline] = c;
						xline++;
					}
					xline = 0;
					yline++;
				}
			} catch (FileNotFoundException e){
				e.printStackTrace();
			}
		}
		return data;
	}
}

class ex1 {
	public static class Cl {
		int[] coordinate;
		int length;

		public Cl(int[] coordinate, int length) {
			this.coordinate = coordinate;
			this.length = length;
		}
	}

	public static ArrayList<Cl> check_square(int x, int y, char[][] input, int length){
		ArrayList<Cl> results = new ArrayList<>();
		int max_distance = 0;

		if (x > y){
			max_distance = length -1 - x;
		}else{
			max_distance = length -1 	- y;
		}

		for(int i = 1; i <= max_distance; i++){
			if (input[i+x][y] == '#' && input[x][i+y] == '#' && input[i+x][i+y] == '#'){
				results.add(new Cl(new int[]{x, y}, i - x + 1));
			}
		}
		return results;
	}

	public static int count_squares(char[][] input, int length){
		ArrayList<Cl> results = new ArrayList<>();

		for(int i = 0; i < length; i++){
			for(int j = 0; j < length; j++){
				if (input[i][j] == '#'){
					ArrayList<Cl> squares = check_square(i, j, input, length);
					results.addAll(squares);
				}
			}
		}

		for (Cl cl : results) {
		    System.out.println(
		        "Square at (" + cl.coordinate[0] + ", " + cl.coordinate[1] +
		        ") with length " + cl.length
		    );
		}

		return results.size();
	}
}

class ex2 {
	public static ArrayList<int[][]> check_rotated_square(int x, int y, char[][] input, int length){
	    ArrayList<int[][]> results = new ArrayList<>();

	    for (int i = 1; i < length; i++) {
	        for (int j = 0; j < length; j++) {
	            int x2 = x + i, y2 = y + j;
	            int x3 = x + i - j, y3 = y + j + i;
	            int x4 = x - j, y4 = y + i;

	            if (x4 < 0 || x2 >= length || y3 >= length) continue;

	            if (input[x2][y2] == '#' && input[x3][y3] == '#' && input[x4][y4] == '#') {
	                results.add(new int[][]{{x,y},{x2,y2},{x3,y3},{x4,y4}});
	            }
	        }
	    }
	    return results;
	}

	public static int count_squares(char[][] input, int length){
		ArrayList<int[][]> results = new ArrayList<>();

		for(int i = 0; i < length; i++){
			for(int j = 0; j < length; j++){
				if (input[i][j] == '#'){
					ArrayList<int[][]> squares = check_rotated_square(i, j, input, length);
					results.addAll(squares);
				}
			}
		}

		for (int[][] cl : results) {
			System.out.println("Square: " + Arrays.deepToString(cl));
		}

		return results.size();
	}
}

public class day3 {
	public static void main(String[] args) {
		File input = new File("input.txt");
		char[][] input_matrix = readFile.readInputFile(input);

		System.out.println(ex1.count_squares(input_matrix, readFile.get_input_length(input)));
		System.out.println(ex2.count_squares(input_matrix, readFile.get_input_length(input)));
	}
}