package advanced.collections;

import java.util.Iterator;
import java.util.Vector;

public class Vct {

    public static void main(String[] args) {

        /* VECTOR is similar to arrays
        *  VECTOR is synchronized
        *  VECTOR is legacy
        *
        */

        Vector<Integer> v = new Vector<>(10);

        v.add(100);
        v.add(200);
        v.add(50);

        Iterator<Integer> i = v.iterator();

        while (i.hasNext()) {
            System.out.println(i.next());
        }

    }

}
