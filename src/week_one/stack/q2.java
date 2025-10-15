package week_one.stack;

/**
 * 괄호 문자열이 올바른지 판별하라.
 *
 * 예: "(()())" → 올바름, "(())(" → 올바르지 않음
 */
public class q2 {
    char[] stack;
    int size;
    int top;

    final char check1 = '(';
    final char check2 = ')';

    public q2(int size){
        stack = new char[size];
        this.size = size;
        top = -1;
    }
    public void put(char i){
        if(top >= size - 1) throw new RuntimeException("스택 가득참");
        this.top++;
        stack[this.top] = i;
    }

    public int pop(){
        if(top<0) throw new RuntimeException("스택 내 값 없음");
        int output = stack[this.top];
        this.top--;
        return output;
    }

    public boolean isEmpty(){
        return top == -1;
    }

    public boolean isValidPattern(String s){
        for(char c: s.toCharArray()){
            if(c==check1){
                put(c);
            } else if(c==check2){
                if(isEmpty()) return false;
                pop();
            }
        }
        return isEmpty();
    }
}
