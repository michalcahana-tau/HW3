package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {
	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
        // Helper
        Map<Character, Map<String, Integer>> map = new HashMap<>();

        for (Map<Character, Set<String>> dict: mapsList){
            for (Character c : dict.keySet()){
                if (!map.containsKey(c)){ // c not in map
                    map.put(c, new HashMap<>()); // add it 
                }
            Map<String, Integer> innerCounts = map.get(c); 
            for (String s: dict.get(c)){ //for string in the set {string1, string2...}
                int old = innerCounts.getOrDefault(s,0); // avoids null
                innerCounts.put(s,old+1); // add one to the count
                }
            
            }
        }
        Map<Character, Integer> result = new HashMap<>();
        for(Character c: map.keySet()){
            int max = 0;
            for (int cnt: map.get(c).values()){
                if(cnt > max){ max = cnt;}
            }
            result.put(c,max);
        }
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sorted =  new ArrayList<>(lst); // modifiable
		class WeirdComparator implements Comparator<Integer>{
			@Override
			public int compare(Integer a, Integer b){
				int res = 0;
				if (Math.cos(a%p) < Math.cos(b%p)){ res = -1;};
				if (Math.cos(a%p) > Math.cos(b%p)){ res =  1;};
				return res;
			}}
		Collections.sort(sorted,new WeirdComparator());
		return sorted;
		}
}
