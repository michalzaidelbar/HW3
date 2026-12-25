package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> res = new HashMap<>();

		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> map: mapsList) {
			for (Map.Entry<Character, Set<String>> entry: map.entrySet()) {
				Character key = entry.getKey();
				res.putIfAbsent(key, 0);
				counts.putIfAbsent(key, new HashMap<>());

				Map<String, Integer> entryCount = counts.get(key);
				for (String str: entry.getValue()) {
					Integer currentCount = entryCount.getOrDefault(str, 0) + 1;
					entryCount.put(str, currentCount);  // updates the count
					if (res.get(key) < currentCount) {
						res.put(key, currentCount);
					}
				}
			}
		}
		
		return res;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sortedList = new ArrayList<>(lst);
		
		Comparator<Integer> weirdCompare = new Comparator<Integer>() {
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		};

		Collections.sort(sortedList, weirdCompare);

		return sortedList;
	}
}
