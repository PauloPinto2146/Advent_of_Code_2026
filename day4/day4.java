import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;

class readFile {
	public static ArrayList<String> readInputFile(File f){
		ArrayList<String> res = new ArrayList<>();
		if (f.canRead()) {
			try {
				Scanner reader = new Scanner(f);
				while (reader.hasNextLine()){
					String line = reader.nextLine().trim();
					if (!line.isEmpty()) res.add(line);
				}
			} catch (FileNotFoundException e){
				e.printStackTrace();
			}
		}
		return res;
	}
	public static ArrayList<String> readInputFileEx2(File f){
		ArrayList<String> res = new ArrayList<>();
		String wholeLine = "";
		if (f.canRead()) {
			try {
				Scanner reader = new Scanner(f);
				while (reader.hasNextLine()){
					String line = reader.nextLine().trim();
					wholeLine += line;
				}
			} catch (FileNotFoundException e){
				e.printStackTrace();
			}
		}
		res.add(wholeLine);
		return res;
	}
}

class ex1 {

	public static class UpdateRes {
		ArrayList<Character> sequence;
		boolean valid_bool;

		public UpdateRes() {
			this.sequence = new ArrayList<>();
			this.valid_bool = false;
		}

		public UpdateRes(ArrayList<Character> sequence, boolean valid_bool) {
			this.sequence = sequence;
			this.valid_bool = valid_bool;
		}
	}

	public static boolean rotate(HashMap<Integer,Integer> missing_indexes, int last_i){
		int max_l = 5;
		for (int m = last_i; m >= 0; m--){
			if (!missing_indexes.containsKey(m)) continue;
			if (missing_indexes.get(m) < max_l){
				missing_indexes.put(m, missing_indexes.get(m) + 1);
				return true;
			}
			missing_indexes.put(m, 0);
		}
		return false;
	}

	public static UpdateRes update_instruction(ArrayList<Character> old_sequence, String k){
		System.out.println("old_sequence = "+ old_sequence);
		int l = old_sequence.size();

		if (old_sequence.size() == 0){
			ArrayList<Character> init_sequence = new ArrayList<Character>();
			init_sequence.add('r');
			UpdateRes up_res = new UpdateRes(init_sequence, false);
			return up_res;
		}

		ArrayList<Character> new_sequence = new ArrayList<>(old_sequence); 
		HashMap<Integer,Integer> missing_indexes = new HashMap<>();

		int i = 0;
		int last_i = 0;
		for(char c: old_sequence){
			if (c == '?'){
				missing_indexes.put(i, 0);
				last_i = i;
			}
			i++;
		}
		System.out.println("missing_indexes = " + missing_indexes);

		char[] sequence = "roygbv".toCharArray();

		// while the last character is still not with index 5, keep going
		boolean more = true;
		while (more){
			for (int m: missing_indexes.keySet()){
			    new_sequence.set(m, sequence[missing_indexes.get(m)]);
			}
			if (test_sequence(new_sequence, k)){
			    return new UpdateRes(new_sequence, true);
			}
			more = rotate(missing_indexes, last_i);
		}

		// If failed, return the old sequence
		return new UpdateRes(old_sequence, false);
	}

	public static boolean test_sequence(ArrayList<Character> sequence_to_test, String k){
		// This function tells me if instruction fits the string

		int max_l = sequence_to_test.size();

		int i = 0;
		for(char c: k.toCharArray()){
			if ((c == sequence_to_test.get(i)) || (c == '?')) {
				i++;
				if (i == max_l){ 
					i = 0;
				}
				continue;
			}
			else return false;
		}

		return true;
	}

	public static ArrayList<Character> get_best_instruction(String k, int l){
		UpdateRes update_res = new UpdateRes();
		ArrayList<Character> best_instruction = new ArrayList<Character>();

		char[] sequence = "roygbv".toCharArray();
		
		for (char c: k.toCharArray()){
			best_instruction.add(c);
			update_res = update_instruction(best_instruction, k);
			if (update_res.valid_bool){
				return update_res.sequence;
			}
			best_instruction = update_res.sequence;
		}
		return update_res.sequence;
	}

	public static int instructions_count(ArrayList<String> input){
		int res = 0;
		for (String k: input){
			res += get_best_instruction(k, k.length()).size();
		}
		return res;
	}

	public static int min_period(String k){
	    for (int p = 1; p <= k.length(); p++){
	        char[] seq = new char[p];
	        boolean ok = true;
	        for (int i = 0; i < k.length() && ok; i++){
	            char c = k.charAt(i);
	            if (c == '?') continue;
	            int idx = i % p;
	            if (seq[idx] == '\0') seq[idx] = c;
	            else if (seq[idx] != c) ok = false;
	        }
	        if (ok) return p;
	    }
	    return k.length();
	}

	public static int instructions_count_fast(ArrayList<String> input){
	    int res = 0;
	    for (String k: input){
	        res += min_period(k);
	    }
	    return res;
	}
}

public class day4 {
	public static void main(String[] args) {
		File input = new File("input.txt");
		ArrayList<String> inputFile = readFile.readInputFile(input);
		System.out.println(ex1.instructions_count(inputFile));
		ArrayList<String> inputFile2 = readFile.readInputFileEx2(input);
		System.out.println(ex1.instructions_count_fast(inputFile2));
	}
}