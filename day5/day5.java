import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;
import java.util.ArrayDeque;

class readFile {
	public static ArrayList<String> readInputFile(File f){
		ArrayList<String> res = new ArrayList<>();
		String aux = new String();
		if (f.canRead()) {
			try {
				Scanner reader = new Scanner(f);
				while (reader.hasNextLine()){
					String line = reader.nextLine();
					for (char c: line.toCharArray()){
						if ((c!=']') && (c!=' ')){
							aux += c;
						}
						if (c==']'){
							aux += c;
							res.add(aux);
							aux = "";
						}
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
	public static int append(int currentValue, int a){
		return Integer.parseInt(String.valueOf(currentValue) + String.valueOf(a));
	}
	public static int multiply(int currentValue, int a){
		return currentValue*a;
	}
	public static int div(int currentValue, int a){
		return currentValue / a;
	}
	public static int replace(int currentValue, int a, int b){
		String res = new String();
		String currentValue_string = String.valueOf(currentValue);
		char a_char = Character.forDigit(a, 10);
		char b_char = Character.forDigit(b, 10);

		for(char c: currentValue_string.toCharArray()){
			if (c == a_char){
				res += b_char;
			}else{
				res += c;
			}
		}
		return Integer.parseInt(res);
	}

	public static int oct(int v) {
		if (v == 0) return 0;
		String res = "";
		while (v > 0) {
			res = (v % 8) + res;
			v = v/8;
		}
		return Integer.parseInt(res);
	}

	public static int bksp(int currentValue){
		if (currentValue < 10){
			return 0;
		}
		String res = String.valueOf(currentValue);
		return Integer.parseInt(res.substring(0, res.length() - 1));
	}


	public static ArrayList<ArrayList<String>> get_all_combinations(ArrayList<String> buttons){
		ArrayList<ArrayList<String>> res = new ArrayList<>();

		// Sequências com 1 botão
		for (String a : buttons) {
			res.add(new ArrayList<>(List.of(a)));
		}

		// Sequências com 2 botões
		for (String a : buttons) {
			for (String b : buttons) {
			res.add(new ArrayList<>(List.of(a, b)));
			}
		}

		// Sequências com 3 botões
		for (String a : buttons) {
			for (String b : buttons) {
				for (String c : buttons) {
					res.add(new ArrayList<>(List.of(a, b, c)));
				}
			}
		}
		System.out.println(res);
		return res;
	}

	public static int sum_all_possible(ArrayList<String> buttons){
		Set<Integer> results = new HashSet<>();
		results.add(0);
		int aux = 0;

		for (ArrayList<String> al: get_all_combinations(buttons)){
			for (String s: al){
				if (s.equals("[bksp]")){
					aux = bksp(aux);
				}else if (s.equals("[oct]")){
					aux = oct(aux);
				}else if (s.startsWith("[/")){
					String num = s.substring(2, s.length() - 1);
					int a = Integer.parseInt(num);
					aux = div(aux, a);
				}else if (s.startsWith("[*")){
					String num = s.substring(2, s.length() - 1);
					int a = Integer.parseInt(num);
					aux = multiply(aux, a);
				}else if(s.contains("->")) {
					String first_num = s.substring(1, s.length() - 4);
					String second_num = s.substring(4, s.length() - 1);
					int a = Integer.parseInt(first_num);
					int b = Integer.parseInt(second_num);
					aux = replace(aux, a, b);
				}else{
					String num = s.substring(1, s.length() - 1);
					int a = Integer.parseInt(num);
					aux = append(aux, a);
				}
			}
			results.add(aux);
			aux = 0;
		}
	int sum = 0;
	for (int r : results) sum += r;
	return sum;

	}
}

class ex2 {
	static int press(String s, int v) {
		int res = 0;
		if (s.equals("[bksp]")){
			res = ex1.bksp(v);
		}else if (s.equals("[oct]")){
			res = ex1.oct(v);
		}else if (s.startsWith("[/")){
			String num = s.substring(2, s.length() - 1);
			int a = Integer.parseInt(num);
			res = ex1.div(v, a);
		}else if (s.startsWith("[*")){
			String num = s.substring(2, s.length() - 1);
			int a = Integer.parseInt(num);
			res = ex1.multiply(v, a);
		}else if(s.contains("->")) {
			String first_num = s.substring(1, s.length() - 4);
			String second_num = s.substring(4, s.length() - 1);
			int a = Integer.parseInt(first_num);
			int b = Integer.parseInt(second_num);
			res = ex1.replace(v, a, b);
		}else{
			String num = s.substring(1, s.length() - 1);
			int a = Integer.parseInt(num);
			res = ex1.append(v, a);
		}
		if (res > 9999){
			res = v;
		}
		return res;
	}

	public static int sum_all_possible(ArrayList<String> buttons) {
		Set<Integer> seen = new HashSet<>();
		seen.add(0);

		boolean changed = true;
		while (changed) {
			changed = false;
			for (int v : new ArrayList<>(seen)) {
				for (String b : buttons) {
					if (seen.add(press(b, v))) changed = true;
				}
			}
		}

		int sum = 0;
		for (int x : seen) sum += x;
		return sum;
	}
}


public class day5 {
	public static void main(String[] args) {
		File input = new File("input.txt");
		ArrayList<String> inputFile = readFile.readInputFile(input);
		System.out.println(inputFile);
		System.out.println(ex1.sum_all_possible(inputFile)); // 18798
		System.out.println(ex2.sum_all_possible(inputFile)); // 41088027
	}
}