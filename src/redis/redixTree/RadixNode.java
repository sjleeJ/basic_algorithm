package redis.redixTree;

import java.util.HashMap;
import java.util.Map;

public class RadixNode {
    String keyPart; // prefix 조각
    Map<Character, RadixNode> children = new HashMap<>();
    String value; // 메시지 저장

    RadixNode(String keyPart) {
        this.keyPart = keyPart;
    }
}
