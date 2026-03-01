package Demo_SS14;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        // Set
        Set<String> female = new TreeSet<>();
        female.add("Hà Bích Ngọc");
        female.add("Hồ Khánh Linh");
        female.add("Trần Thị Khánh Huyền");
        female.add("Nguyễn Hữu Đại");

        for (String s : female) {
            System.out.println(s);
        }
        System.out.println(female);

        // Iterator
        Iterator<String> iterator = female.iterator();
        while (iterator.hasNext()) {
            String s = iterator.next();
            if (s.equals("Nguyễn Hữu Đại")){
                iterator.remove();
            }
        }

        System.out.println(female);

        Set<Integer> numbers1 = new HashSet<>();
        numbers1.add(1);
        numbers1.add(2);
        numbers1.add(3);
        numbers1.add(4);
        numbers1.add(5);
        Set<Integer> numbers2 = new HashSet<>();
        numbers2.add(5);
        numbers2.add(6);
        numbers2.add(7);
        numbers2.add(8);



    }
}
