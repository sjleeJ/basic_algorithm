package redis.redixTree;

public class RadixTree {
    private RadixNode root = new RadixNode("");

    public void insert(String key, String value){
        RadixNode node = root;
        for(char c: key.toCharArray()){
            //putIfAbsent가 뭐고
            node.children.putIfAbsent(c, new RadixNode(""+c));
            //이건 왜 굳이 node에 또 아래것을 넣는거지 이렇게 하면 다시 for문돌때 -> 아 아래거가 들어가는구나
            node = node.children.get(c);
        }
        node.value = value;
    }

    public String search(String key){
        RadixNode node = root;
        for(char c: key.toCharArray()){
            if(!node.children.containsKey(c)) return null;
            node = node.children.get(c);
        }
        return node.value;
    }
}
