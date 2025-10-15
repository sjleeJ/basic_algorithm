package week_two.hashMap;

import java.util.LinkedList;
import java.util.Objects;

//기본적인 자료구조 hashMap구현
public class MyHashMap<K,V> {
    private static class Node<K,V>{
        K key;
        V value;
        Node<K,V> next;

        Node(K key, V value){
            this.key = key;
            this.value = value;
        }
    }

    private static final int DEFAULT_SIZE = 16;
    private Node<K,V>[] table;

    public MyHashMap() {
        table = new Node[DEFAULT_SIZE];
    }

    public int hash(K key){
        return (key == null) ? 0 : Math.abs(key.hashCode() % DEFAULT_SIZE);
    }

    public void put(K key, V value) {
        int index = hash(key);
        Node<K,V> newNode = new Node<>(key,value);

        Node<K,V> current = table[index];
        if (current == null){
            table[index] = newNode;
            return;
        }
        Node<K, V> prev = null;
        while(current != null){
            if(Objects.equals(current.key, key)){
                current.value = value;
                return;
            }
            prev = current;
            current = current.next;
        }
        prev.next = newNode;
    }

    public V get(K key){
        int index = hash(key);
        Node<K, V> current = table[index];
        while(current != null){
            if(Objects.equals(current.key, key)){
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public void remove(K key){
        int index = hash(key);
        Node<K,V> current = table[index];
        Node<K,V> prev = null;

        while(current != null){
            if(Objects.equals(current.key, key)) {
                if(prev == null) table[index] = current.next;
                else prev.next = current.next;
                return;
            }
            prev = current;
            current = current.next;
        }
    }


}
