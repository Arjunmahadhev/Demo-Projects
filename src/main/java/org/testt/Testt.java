package org.testt;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Testt {

	public static final Map<Character, String> keyPad = new HashMap<Character, String>();
	static {
		keyPad.put('2', "abc");
		keyPad.put('3', "def");
		keyPad.put('4', "ghi");
		keyPad.put('5', "jkl");
		keyPad.put('6', "mno");
		keyPad.put('7', "pqrs");
		keyPad.put('8', "tuv");
		keyPad.put('9', "wxyz");
	}

	public List<String> findCombnations(String digits) {
		List<String> res = new ArrayList<String>();
		backtrack(res, new StringBuilder(), digits, 0);
		return res;
	}

	public static void backtrack(List<String> result, StringBuilder current, String digits, int index) {
		if(index == digits.length()) {
			result.add(current.toString());
			return;
		}
		char digit = digits.charAt(index);
		String letters = keyPad.get(digit);
		if (letters == null) {
			backtrack(result, current, digits, index + 1);
			return;
		}
		for (char letter : letters.toCharArray()) {
			current.append(letter);
			backtrack(result, current, digits, index + 1);
			current.deleteCharAt(current.length() - 1);
		}
	}

	public static void main(String[] args) {
		Testt testt = new Testt();
		String input = "567";
		System.out.println(testt.findCombnations(input));
	}

}
