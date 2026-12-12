package Day24;

import java.util.HashSet;
import java.util.Set;

public class HashSetBasics {
    static void main(String[] args) {
        Set<Integer>st= new HashSet<>();
        st.add(10);
        st.add(10);st.add(10);
        st.add(10);
        st.add(20);
        st.add(20);
        st.add(20);
        System.out.println(st);

    }
}
