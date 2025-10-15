package week_two.set;

import java.util.*;

/**
 * LRU Cache 구현
 * 최근 사용한 순서를 기록하는 캐시를 구현하라.
 *
 * HashMap + Doubly Linked List 조합이 필요한 이유는?
 *
 * HashSet으로만 구현했을 때는 어떤 한계가 있는가? 자주 사용안하는 캐시를 삭제해야하는데 빈도수를 알 수 없다.
 */
public class q3 {
    LinkedList<HashMap<Integer, Integer>> lruCacheData = new LinkedList<>();


    public void putData(int data){
        lruCacheData.forEach(it->{
            int getValue = it.get(data);
            if(getValue!=0) {
                it.put(data, ++getValue);
                lruCacheData.addFirst(it);
            }
        });
    }
}
