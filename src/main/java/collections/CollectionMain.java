package collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

public class CollectionMain {
    static void main() {
        List<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(10);
        nums.add(30);

//        System.out.println(nums.getFirst());
//        System.out.println(nums.getLast());
//
//        System.out.println(nums.size());
//        System.out.println(nums.indexOf(20));

        Set<String> names = new TreeSet<>();
        names.add("NLTech");
        names.add("Java");
        names.add("StreamAPI");
        names.add("NLTech");
        names.add("Anuj");
        names.add("Mohan");
        names.add("Kiran");

        Iterator<String> iterator = names.iterator();
//        while (iterator.hasNext()) {
//            System.out.println(iterator.next());
//        }

        Queue<String> nameQueue = new LinkedList<>();

        nameQueue.add("NLTech");
        nameQueue.add("Java");
        nameQueue.add("StreamAPI");
        nameQueue.add("Anuj");

//        while(!nameQueue.isEmpty()) {
//            System.out.println(nameQueue.poll());
//        }

        Map<String, Integer> studentsRollNumberMap = new LinkedHashMap<>();
        studentsRollNumberMap.put("Lakshay", 56);
        studentsRollNumberMap.put("Harsh", 23);
        studentsRollNumberMap.put("Sushil", 56);
        studentsRollNumberMap.put("Kiran", 92);
        studentsRollNumberMap.put("Harsh", 45);

        System.out.println(studentsRollNumberMap.keySet());

        for (String key : studentsRollNumberMap.keySet()) {
            System.out.println(key + ":" + studentsRollNumberMap.get(key));
        }


    }
}
