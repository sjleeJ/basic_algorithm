package stack;

import java.util.Arrays;

//문자열을 스택을 이용해 뒤집어라.
public class q3 {
    public char[] stack;
    private int size;
    private int top;

    public q3(int size){
        stack = new char[size];
        this.size = size;
        this.top = -1;
    }

    public void put(char c){
        if(top == size-1) throw new IllegalStateException("stack over flow");
        this.top++;
        stack[this.top]=c;
    }

    public char pop(){
        if(this.top == -1)  throw new IllegalStateException("stack no value");
        char c = stack[this.top];
        this.top--;
        return c;
    }

    public boolean isEmpty(){
        return this.top == -1;
    }

    //기본 반복문 O(n)
    public String isChane(String s){
        char[] array = s.toCharArray();
        char[] result = new char[array.length];
        int j = 0;
        for(int i=array.length;i>0;i--){
            result[j] = array[i-1];
            j++;
        }
        return new String(result);
    }

    //포인트 2개 두고 바꿔
    public String isChange2(String s){
        char[] input = s.toCharArray();
        int left = 0;
        int right = input.length-1;

        while(left<right){
            char temp = input[left];
            input[left] = input[right];
            input[right] = temp;
            left++;
            right--;
        }
        return new String(input);
    }

    public String reverseWithStack(String s){
        q3 stack = new q3(s.length());

        for(char c:s.toCharArray()) stack.put(c);

        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()) sb.append(stack.pop());
        return sb.toString();
    }

    public String reverseRecursive(String s){
        if(s.isEmpty()) return s; // 기저 조건
        return reverseRecursive(s.substring(1)) + s.charAt(0);
    }

}
