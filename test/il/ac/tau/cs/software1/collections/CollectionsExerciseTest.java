package il.ac.tau.cs.software1.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/*
 * Sanity checks for Part D (Questions 14 - 15).
 * You are welcome to add tests of your own.
 *
 * List.of, Map.of and Set.of create collections that cannot be changed. If your method tries
 * to change its input, the test fails with an UnsupportedOperationException.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
class CollectionsExerciseTest {

    // ----------------------------------------------------------- Question 14
    @Test
    void partDtesting2() {
        
    // The remainders modulo 7 are:     1, 2, 3, 3,  0
    List<Integer> numbers = List.of(1, 2, 3, 10, 14);
    List<Integer> sorted =  new ArrayList<>(numbers);
    int p = 7;

    class WeirdComparator implements Comparator<Integer>{
        @Override
        public int compare(Integer a, Integer b){
            int res = 0;
            if (Math.cos(a%p) < Math.cos(b%p)){ res = -1;};
            if (Math.cos(a%p) > Math.cos(b%p)){ res =  1;};
            return res;
        }
        }
        Collections.sort(sorted,new WeirdComparator());
        System.out.println(sorted);
    }

    @Test
    void partDtesting1() {
        // The input - mapsList
        List<Map<Character, Set<String>>> mapsList = List.of(
                Map.of('a', Set.of("tt"), 'c', Set.of("gg")),
                Map.of('a', Set.of("kk", "mm"), 'b', Set.of("hh")),
                Map.of('a', Set.of("kk"), 'b', Set.of("yy")));

        // Helper:
        Map<Character, Map<String, Integer>> map = new HashMap<>();
        
        // Main loop:
        for (Map<Character, Set<String>> dict: mapsList){ // Map: map
            for (Character c : dict.keySet()){ // Character: Set 
                if (!map.containsKey(c)){ // c not in map
                    map.put(c, new HashMap<>()); // add it 
                }

            Map<String, Integer> innerCounts = map.get(c); 

            for (String s: dict.get(c)){ // For string in the set {string1, string2...}
                Integer old = innerCounts.getOrDefault(s,0); // avoids old = null
                innerCounts.put(s,old+1); // increment
                }
                
            }
        
        System.out.println(map);
        }
        Map<Character, Integer> result = new HashMap<>();
        for(Character c: map.keySet()){
            int max = 0;
            for (int cnt: map.get(c).values()){
                if(cnt > max){ max = cnt;}
            }
            result.put(c,max);
        }
        System.out.println("Result:");
        System.out.println(result);

    }
    @Test
    void q14_processDicts() {
        List<Map<Character, Set<String>>> mapsList = List.of(
                Map.of('a', Set.of("tt"), 'c', Set.of("gg")),
                Map.of('a', Set.of("kk", "mm"), 'b', Set.of("hh")),
                Map.of('a', Set.of("kk"), 'b', Set.of("yy")));
        // 'a' is mapped to "kk" in two dictionaries. 'b' appears in two dictionaries,
        // but it is not mapped to the same string in both of them.
        assertEquals(Map.of('a', 2, 'b', 1, 'c', 1), CollectionsExercise.processDicts(mapsList));
    }

    @Test
    void q14_processDictsCountsDictionaries() {
        List<Map<Character, Set<String>>> mapsList = List.of(
                Map.of('x', Set.of("a", "b"), 'y', Set.of("p")),
                Map.of('x', Set.of("a"), 'y', Set.of("q")),
                Map.of('x', Set.of("c", "a"), 'y', Set.of("r")));

        // 'x' is mapped to "a" in all three dictionaries, and 'y' to three different strings
        assertEquals(Map.of('x', 3, 'y', 1), CollectionsExercise.processDicts(mapsList));
    }

    // ----------------------------------------------------------- Question 15

    @Test
    void q15_weirdSort() {
        // The remainders modulo 7 are:     1, 2, 3, 3,  0
        List<Integer> numbers = List.of(1, 2, 3, 10, 14);

        // cos(3) < cos(2) < cos(1) < cos(0), and 3 stays before 10, as in the given list
        assertEquals(List.of(3, 10, 2, 1, 14), CollectionsExercise.weirdSort(numbers, 7));
    }

    @Test
    void q15_weirdSortReturnsANewList() {
        List<Integer> numbers = new ArrayList<>(List.of(5, 4, 3, 2, 1));

        List<Integer> sorted = CollectionsExercise.weirdSort(numbers, 11);

        assertEquals(List.of(3, 4, 2, 5, 1), sorted);
        assertEquals(List.of(5, 4, 3, 2, 1), numbers);
        assertNotSame(numbers, sorted);
    }
}
