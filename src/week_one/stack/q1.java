package week_one.stack;

//정수를 스택에 넣고(pop/push) 마지막에 넣은 순서대로 출력하라.
public class q1 {
    int[] stack;
    int size;
    int top;

    q1(int size) {
        stack = new int[size];
        this.size = size;
        this.top = -1;
    }

    public void put(int i){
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

}
