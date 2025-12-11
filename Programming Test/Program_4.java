import java.util.*;

class Program4 {
    public static void main(String[] args) {
        int[] arr = {1,2,8,9,12,46,76,82,15,20,30};
        Map<Integer,Integer> map = new HashMap<>();

        for(int i=1;i<=9;i++) map.put(i,0);

        for(int n : arr) {
            for(int i=1;i<=9;i++) {
                if(n % i == 0)
                    map.put(i, map.get(i) + 1);
            }
        }

        System.out.println(map);
    }
}
