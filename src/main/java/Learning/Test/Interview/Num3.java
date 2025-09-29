package Learning.Test.Interview;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Num3 {
    public static void main(String[] args) {
        int j=0;
        for (int i = 0; i < 100; i++) {
            j++;
        }
       Map map= new ConcurrentHashMap();
        System.out.println(j);
    }
}
