import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

import java.util.HashSet;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;

class readFile {
	public static HashMap<String, ArrayList<ArrayList<String>>> readInputFile(File f){
		HashMap<String, ArrayList<ArrayList<String>>> res = new HashMap<>();

		if (f.canRead()) {
			try (Scanner reader = new Scanner(f)) {
				while (reader.hasNextLine()){
					String line = reader.nextLine().trim();
					String point = new String();

					for (char c: line.toCharArray()){
						if (c == ' '){
							break;
						}
						point += c;
					}
					ArrayList<String> values = new ArrayList<>();
					// is / is at / is between
					if (line.contains("is at")){
						String command = "is at";
						String coords_string = line.substring(point.length()).replace("is at", "");
						String[] coords = coords_string.split(",");
						
						values.add(command);
						values.add(coords[0].replace(" ",""));
						values.add(coords[1].replace(" ",""));
					} else if (line.contains("is between")){
						String command = "is between";
						String coords_string = line.substring(point.length()).replace("is between", "");
						String[] coords = coords_string.split("and");
						
						values.add(command);
						values.add(coords[0].replace(" ",""));
						values.add(coords[1].replace(" ",""));
					} else{
						String command = "is";
						String coords_string = line.substring(point.length()).replace("is", "");
						String[] distance_fromCoord = coords_string.split("from");
						String[] distance = distance_fromCoord[0].split(",");
						String fromCoord = distance_fromCoord[1].replace(" ","");

						values.add(command);
						values.add(distance[0].replace(" ",""));
						values.add(distance[1].replace(" ",""));
						values.add(fromCoord);
					}
					res.computeIfAbsent(point, k -> new ArrayList<>()).add(values);
				}
			} catch (FileNotFoundException e){
				e.printStackTrace();
			}
		}
		return res;
	}
}

class ex1 {
	public static int[] getCoords_aux(HashMap<String, ArrayList<ArrayList<String>>> input, String name){
		ArrayList<String> v = input.get(name).get(0);
		String command = v.get(0);

		if (command.equals("is at")){
			return new int[]{Integer.parseInt(v.get(1)), Integer.parseInt(v.get(2))};

		} else if (command.equals("is between")){
			int[] a = getCoords_aux(input, v.get(1));
			int[] b = getCoords_aux(input, v.get(2));
			return new int[]{(a[0] + b[0]) / 2, (a[1] + b[1]) / 2};

		} else {
			int dx = Integer.parseInt(v.get(1));
			int dy = Integer.parseInt(v.get(2));
			int[] origin = getCoords_aux(input, v.get(3));
			return new int[]{origin[0] + dx, origin[1] + dy};
		}
	}

	public static int[] getCoords(HashMap<String, ArrayList<ArrayList<String>>> inputFile){
		return getCoords_aux(inputFile, "SHOVEL");
	}
}

class ex2 {

}

public class day7 {
	public static void main(String[] args) {
		File input = new File("input.txt");
		HashMap<String, ArrayList<ArrayList<String>>> inputFile = readFile.readInputFile(input);		int[] shovel = ex1.getCoords(inputFile);
		System.out.println(shovel[0] + "," + shovel[1]);
	}
}