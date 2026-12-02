/*
--- Day 2: Fulminating Farmland ---
You ride the train to its first stop: a large farm surrounded by fields. The Elves explain that you're not actually here for anything the farm grows; apparently, this farm also collects thunder from passing storms. This explains the surprisingly rumbly crates being loaded onto the train.

In an attempt to distance yourself from the noise, you take a walk and explore some of the farm. After a few minutes, you come across some Elves tinkering with an interesting-looking robot.

From a brief conversation, you learn that the robot's job is to follow a long series of colorful waypoints, automatically watering, fertilizing, and weeding as it travels. The Elves are trying to figure out how far the robot's current program will take it.

The waypoints appear in a repeating pattern of six colors: red (r), orange (o), yellow (y), green (g), blue (b), and violet (v). The robot starts at a red waypoint. So, the first few waypoints look like this:

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv...
The robot has a program (your puzzle input) which tells it which color of waypoint to go to next. The robot always goes to the very next waypoint of the indicated color. So, if the robot were at a red waypoint, an instruction of o would cause it to travel a distance of 1 (to the waypoint directly in front of it), while an instruction of r would cause it to travel a distance of 6 before it found the next red waypoint.

For example, using ^ to mark the robot's current position, suppose the robot had a program of obbvb:

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
^ initial robot position

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
 ^ robot travels distance 1 to next orange waypoint

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
    ^ robot travels distance 3 to next blue waypoint

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
          ^ robot travels distance 6 to next blue waypoint

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
           ^ robot travels distance 1 to next violet waypoint

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
                ^ robot travels distance 5 to next blue waypoint
After these instructions, the robot has traveled a total distance of 16.

Here are a few more examples:

A robot with program roygbv would travel a total distance of 11.
A robot with program vbgyor would travel a total distance of 30.
A robot with program vvvvvv would travel a total distance of 35.
However, the robot's actual program is much longer. Starting at a red waypoint, what distance would the program cause the robot to travel?

Your puzzle answer was 3228.

--- Part Two ---
Unfortunately, you've confirmed the Elves' suspicions: this program simply won't take the robot far enough.

The Elves would just give the robot a longer program, but some of the keys on their keyboard are broken, so they can't type the letters they need. The only thing they can do is rearrange the colors in the existing program.

However, they do know a trick for making the robot travel long distances. Whenever the robot is about to move, it should always get the instruction that would cause it to move the furthest. So, if the robot is at an orange waypoint, it would be best if the robot's next instruction were o (for distance 6); if there aren't any o instructions left, the next-best instruction would be r (for distance 5), and so on.

So, your job is to rearrange the colors in the robot's program so that each color causes the robot to move as far as possible. For example, suppose the robot had an initial program of rybryb:

The robot starts at a red waypoint.
The first instruction in the rearranged program could be r (distance 6), y (distance 2), or b (distance 4), so the first instruction should be r.
The next instruction could again be r (distance 6), y (distance 2), or b (distance 4), so the next instruction should be r.
Next, there are no more r instructions left to use; the options are y (distance 2) or b (distance 4). So, the next instruction should be b.
Now, the options are b (distance 6) or y (distance 4), so the next instruction should again be b.
Finally, the only instructions left are all y, so the last two instructions will both be y (distance 4, then distance 6).
So, the program rybryb could be rearranged into rrbbyy, giving a total distance of 32.

Here are a few more examples:

The program vrvbvg could be rearranged into rvvvbg, a total distance of 33.
The program groovyyoyo could be rearranged for a total distance of 55.
The program roygbvroygbvroygbv could be rearranged for a total distance of 103.
Use the Elves' trick to rearrange the instructions in the program. Starting at a red waypoint, what distance would the rearranged program cause the robot to travel?

Your puzzle answer was 5443.

Both parts of this puzzle are complete! They provide two gold stars: **
*/
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

import java.util.HashMap;

class readFile {
	public static String readInputFile (File f) {
		String data = new String("");
		if (f.canRead()) {
			try{
				Scanner reader = new Scanner(f);
				data = reader.nextLine();
			} catch (FileNotFoundException e){
				e.printStackTrace();
			}
		}
		return data;
	}
}

class ex1 {
	public static String update_path(String done_path, char current_position){
		String first_half_output_path = new String("");
		String second_half_output_path = new String("");
		boolean flag = false;

		for (char c: done_path.toCharArray()){
			if (!flag){
				if (c == current_position){
					flag = true;
					if (!flag){
						first_half_output_path += c;
					}else{
						second_half_output_path += c;
					}
				} else {
					second_half_output_path += c;
				}
			}else{
				first_half_output_path += c;
			}
		}
		return first_half_output_path + second_half_output_path;
	}
	public static int distance(String path_to_walk) {
		String current_path = new String("roygbv");
		char current_pos = 'r';
		int res = 0;
		for (char c: path_to_walk.toCharArray()){
			current_path = update_path(current_path, current_pos);
			for (char current_position: current_path.toCharArray()){
				current_pos = current_position;
				if (current_position == c){
					res++;
					break;
				} else {
					res++;
				}
			}
		}
		return res;
	}
}

class ex2 {
	public static HashMap<Character, Integer> calculate_distances(String path_to_walk, String current_path){
		HashMap<Character, Integer> res = new HashMap<Character, Integer>();
		int steps;
		for (char c: path_to_walk.toCharArray()){
			steps = 0;
			for (char current_position: current_path.toCharArray()){
				if (c == current_position){
					steps++;
					res.put(c, steps);
				} else{
					steps++;
				}
			}
		}
		return res;
	}

	public static char get_further_point(HashMap<Character, Integer> distances){
		char res = 'p';
		int best_distance = 0;
		int this_distance;
		for(char point: distances.keySet()){
			this_distance = distances.get(point);
			if (this_distance > best_distance){
				best_distance = this_distance;
				res = point;
			}
		}

		return res;
	}

	public static String update_path_to_walk(String old_path_to_walk, char to_remove){
		String new_path_to_walk = new String();
		boolean flag = true;
		for (char c: old_path_to_walk.toCharArray()){
			if (c == to_remove && flag){
				flag = false;
			}else{
				new_path_to_walk += c;
			}
		}

		return new_path_to_walk;
	}

	public static int longest_distance(String path_to_walk) {
		String current_path = new String("roygbv");
		String new_path_to_walk = path_to_walk;
		char current_pos = 'r';
		int res = 0;
		for (char c: new_path_to_walk.toCharArray()){
			current_path = ex1.update_path(current_path, current_pos);
			HashMap<Character, Integer> distances = calculate_distances(new_path_to_walk, current_path); 
			char further_point = get_further_point(distances); 
			current_pos = further_point;
			new_path_to_walk = update_path_to_walk(new_path_to_walk, further_point);
			res += distances.get(further_point);
		}
		return res;
	}
}
public class day2 {
	public static void main(String[] args) {
		File input = new File("input.txt");
		String input_string = readFile.readInputFile(input);

		System.out.println(ex1.distance(input_string));
		System.out.println(ex2.longest_distance(input_string));
	}
}