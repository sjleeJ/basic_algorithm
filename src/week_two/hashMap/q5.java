package week_two.hashMap;

import java.util.HashMap;
import java.util.Map;

//전화번호부처럼 이름-번호 매핑(HashMap) 구조를 만들어 검색 기능을 구현하라.
public class q5 {
    Map<String, String> data = new HashMap<>();

    public void add(String name, String number){
        data.put(name, number);
    }

    public String getNumber(String name){
        return data.get(name);
    }
}
