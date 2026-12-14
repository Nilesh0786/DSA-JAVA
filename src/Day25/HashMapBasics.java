package Day25;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapBasics {
    static void main(String[] args) {
        Map<String,String> mapping = new HashMap<>();
        // Insertion in  Map

        mapping.put("in","India");
        mapping.put("en","England");
        mapping.put("us","United States");

        System.out.println(mapping);

        Map<String,String> table = new HashMap<>();
        table.put("br","Brazil");
        System.out.println("Before: "+ table);
        table.putAll(mapping);
        System.out.println("After: " + table);

//        mapping.putIfAbsent("is","India3");
//        System.out.println(mapping);
        // deletion


        // get element by key
        System.out.println(table.get("br"));

        System.out.println(table.getOrDefault("us","NONE"));

        System.out.println(table.containsKey("in"));
        System.out.println(table.containsValue("India"));
        table.replace("in","indosiya");
        System.out.println(table);
        table.remove("en");
        System.out.println(table);

        System.out.println(table.size());
      //  table.clear();
        System.out.println(table.size());
     // ******It is for getting keys ******
        Set<String> keyset = table.keySet();
        System.out.println(keyset);

        // ******It is for getting Values ******
        Collection<String> valueSet = table.values();
        System.out.println(valueSet);
        // ******It is for getting full data including keys and values ******

        Set<Map.Entry<String,String>> entrySet = table.entrySet();
        System.out.println("Printing Entries: "+entrySet);



    }

}
