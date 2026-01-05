import java.util.HashMap;
import java.util.Map;

public class HashPractice {
    public static void main(String[] args){
        int[] keys={1,1,2,3,4};
        
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<keys.length;i++){
            map.put(keys[i], map.getOrDefault(keys[i], 0) + 1);

        }

        for(Map.Entry<Integer, Integer> e:map.entrySet()){
            if(e.getValue()>1){
                System.out.print("Duplicate found "+e.getKey());
            }
    
        }
    }
}