package il.ac.tau.cs.software1.collections;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Set<Character> distinctKeys = new HashSet<Character> ();
		for (Map<Character, Set<String>> map: mapsList) {
			for (Character key: map.keySet()) {
				distinctKeys.add(key);
			}
		}
		Map<Character, Map<String, Integer>> match_counts;
		return null;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		return null;
	}
}
