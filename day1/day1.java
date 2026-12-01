/*
--- Day 1: Dusty Shed ---
"So, you know how we've been having such bad weather?" The Elf's hat is almost blown off her head as she leads you further into the outskirts of the North Pole complex. "The planes haven't been able to fly for a while, which means we're getting quite low on supplies. If we don't get new parts soon, we won't have time to make all the presents for Christmas!"

She leads you around a corner and toward a building you've never been inside. "Of course, we haven't always used planes." You almost trip over a long piece of metal as she slowly pushes open a rusty door on the side of the building. It takes your vision a few moments to adjust to the darkness; at first, all you can make out is dust and cobwebs.

"That brings us to our backup plan." You finally manage to resolve the large machine in the middle of the room: it's a giant Christmas train! Elves are hurriedly cleaning, organizing, loading, and otherwise preparing the train for immediate departure.

The Elf carefully leads you through the chaos. "There's an old rail network that reaches enough of the important facilities near here to get us what we need, if you're quick." Clearly, the Elves have already decided that you will be going on this mission.

To save Christmas, the Elves need you to return with the supplies they need by December 12th.

Collect stars by solving puzzles. Two puzzles will be made available on each day; the second puzzle is unlocked when you complete the first. Each puzzle grants one star. Good luck!

There are only six more types of things that the Elves need to find and load on the train before it can depart. All of the crates, tanks, boxes, and bins are labeled with the ID number of the type of thing they contain; the Elves have even found a list of each container's ID number (your puzzle input) for you to reference.

Unfortunately, although there was clearly a careful inventory management system at work here once, those records seem to have been lost, and so nobody remembers what each ID actually means.

You approach a group of Elves searching for the contraptions, gizmos, and apparatuses. They have had no luck searching through the hundreds of crates, but one of the Elves seems to recall that they used to have a lot of apparatuses and gizmos and contraptions.

Maybe there's a faster way to find what they're looking for: identify the three most common IDs in the list. For example:

57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
In this list, the three most common IDs are 76, 57, and 43. Surely, these are the IDs for the gizmos, contraptions, and apparatuses! (Multiplying these IDs together gives 186276.)

Analyze your list of IDs. What do you get if you multiply together the three IDs which appear most often?

Your puzzle answer was 100387260.

--- Part Two ---
That worked perfectly! The Elves quickly locate all the contraptions, apparatuses, and gizmos they need.

While they're loaded onto the train, you go to help the Elves looking for the remaining three types of things they need: thingamabobs, thingamajigs, and screws. One of the Elves vaguely recalls her grandfather complaining about how he had to walk all the way across the shed every time he needed a thingamajig, thingamabob, or a screw, since there were always so few containers of each.

This time, you'll need to identify the three least common IDs in the list. In the example list above, the three least common IDs are 45, 78, and 55; these multiply together to produce 193050.

Analyze your list of IDs again. What do you get if you multiply together the three IDs which appear least often?

Your puzzle answer was 259561484.

Both parts of this puzzle are complete! They provide two gold stars: **
*/

import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

import java.util.HashMap;
import java.util.Map;

class readFile {
	public static int[] readInputFile (File f) {
		int lines = 0;
		if (f.canRead()) {
			try{
				Scanner reader = new Scanner(f);
				while (reader.hasNextLine()){
					lines++;
					reader.nextLine();				}
				int[] output = new int[lines];

				lines = 0;
				Scanner reader2 = new Scanner(f);
				while (reader2.hasNextLine()){
					String data = reader2.nextLine();
					output[lines] = Integer.parseInt(data);
					lines++;
				}
				return output;
			} catch (FileNotFoundException e){
				e.printStackTrace();
			}
		}
		return new int[0];
	}
}

class ex1 {
	public static int get_lowest_position(int[] top3){
		int res = -1;
		int lowest_value = 100000;

		for (int i = 0;  i < 3; i++){
			if (top3[i] < lowest_value){
				res = i;
				lowest_value = top3[i];
			}
		}

		return res;
	}

	public static int[] getTop3(HashMap<Integer, Integer> ids_occurrences){

		int[] top3_keys = {0,0,0};
		int[] top3_values = {0,0,0};

		int lowest_pos;

		for (Integer i : ids_occurrences.keySet()){
			for (int j = 0;  j < 3; j++){
				if (top3_keys[j] == 0 || ids_occurrences.get(i) > top3_values[j]){
					// Depois de saber que pode se juntar ao top3, temos que achar o mais baixo dos valores
					lowest_pos = get_lowest_position(top3_keys);
					top3_keys[lowest_pos] = i;
					top3_values[lowest_pos] = ids_occurrences.get(i);
					break;
				}
			}
		}

		System.out.println("========top3========");
		for (int i = 0; i<3; i++){
			System.out.print(top3_keys[i]);
			System.out.print(" : ");
			System.out.println(top3_values[i]);
		}
		System.out.println("====================");

		return top3_keys;
	}
	public static int[] getBottom3(HashMap<Integer, Integer> ids_occurrences){

		int[] top3_keys = {0,0,0};
		int[] top3_values = {0,0,0};

		int lowest_pos;

		for (Integer i : ids_occurrences.keySet()){
			for (int j = 0;  j < 3; j++){
				if (top3_keys[j] == 0 || ids_occurrences.get(i) < top3_values[j]){
					// Depois de saber que pode se juntar ao top3, temos que achar o mais baixo dos valores
					lowest_pos = get_lowest_position(top3_keys);
					top3_keys[lowest_pos] = i;
					top3_values[lowest_pos] = ids_occurrences.get(i);
					break;
				}
			}
		}

		System.out.println("========bot3========");
		for (int i = 0; i<3; i++){
			System.out.print(top3_keys[i]);
			System.out.print(" : ");
			System.out.println(top3_values[i]);
		}
		System.out.println("====================");

		return top3_keys;
	}

	public static HashMap<Integer, Integer> get_occurrences(int[] r){

		HashMap<Integer, Integer> ids_occurrences = new HashMap<Integer,Integer>();

		for(int i = 0; i < r.length; i++){
			if (ids_occurrences.get(r[i]) == null){
				ids_occurrences.put(r[i], 1);
			}else{
				ids_occurrences.put(r[i], ids_occurrences.get(r[i]) + 1);
			}
		}

		return ids_occurrences;
	} 

	public static int[] get3MostCommon(int[] r){
		return getTop3(get_occurrences(r));
	}

	public static int[] get3LeastCommon(int[] r){
		return getBottom3(get_occurrences(r));
	}
}

public class day1 {
	public static void main(String[] args) {
		File input = new File("input.txt") ;
		int[] r = readFile.readInputFile(input);

		int[] top3 = ex1.get3MostCommon(r);

		int ex1_res = 1;
		for (int i = 0; i<3; i++){
			ex1_res *= top3[i];
		}
		System.out.println("Exercise 1 result: " + ex1_res);

		int[] bot3 = ex1.get3LeastCommon(r);
		int ex2_res = 1;
		for (int i = 0; i<3; i++){
			ex2_res *= bot3[i];
		}
		System.out.println("Exercise 2 result: " + ex2_res);
	}
}