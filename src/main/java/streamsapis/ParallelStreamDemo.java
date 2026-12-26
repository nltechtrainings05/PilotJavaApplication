package streamsapis;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParallelStreamDemo {
    static void main() {
        int size = 10000;
        List<Integer> nums = new ArrayList<>(size);

        Random random = new Random();
        for(int i=0;i<size;i++){
            nums.add(random.nextInt(100));
        }

        long sequencestartTime = System.currentTimeMillis();
        int sum = nums.stream().map(i->{
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return i*2;
        }).mapToInt(i->i).sum();
        long sequenceEndTime = System.currentTimeMillis();

        long parallelStartTime = System.currentTimeMillis();
        int sum2 = nums.parallelStream().map(i->{
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return i*2;
        }).mapToInt(i->i).sum();
        long parallelEndTime = System.currentTimeMillis();

        System.out.println(sum + " || " + sum2);
        System.out.println((sequenceEndTime-sequencestartTime) + " || " + (parallelEndTime-parallelStartTime));
    }
}
