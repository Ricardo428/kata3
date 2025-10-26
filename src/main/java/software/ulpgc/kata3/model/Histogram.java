package software.ulpgc.kata3.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Histogram implements Iterable<Integer>{
    private final Map<Integer,Integer> histogram;

    public Histogram(){
        histogram = new HashMap<>();
    }

    public void add(int key){
        histogram.put(key,count(key)+1);
    }

    private int count(int key) {
        return histogram.getOrDefault(key,0);
    }

    @Override
    public Iterator<Integer> iterator() {
        return histogram.keySet().iterator();
    }

    public int  size(){
        return histogram.size();
    }
}
