package stack;

//스택을 이용해 중위표기식을 후위표기식으로 변환하라. (심화)

import java.util.Arrays;

/**
 * 중위표기식 (Infix Notation)
 * 우리가 일반적으로 쓰는 수학식 표기법이에요.
 * 연산자가 피연산자 사이에 위치.
 * 괄호와 연산자 우선순위를 고려해야 함.
 *
 * 후위표기식 (Postfix Notation, Reverse Polish Notation, RPN)
 * 연산자가 피연산자 뒤에 오는 표기법이에요.
 * 괄호가 필요 없음 (우선순위가 자동으로 반영됨).
 * 계산을 스택으로 쉽게 할 수 있음.
 */
public class q4 {
    char[] stack;
    int size;
    int top;

    final char[] includeTest={'(',')','+','-','*','%'};

    public q4(int size){
        stack = new char[size];
        this.size = size;
        this.top = -1;
    }

    public void push(char c){
        if(stack.length>size) throw new IllegalStateException("stack 가득참");
        top++;
        stack[top] = c;
    }

    public char pop(){
        if(stack.length == 0 ) throw new IllegalStateException("stack 자료 없음");
        char data = stack[top];
        top--;
        return data;
    }

    public void setValue(String s){
        char[] charArrays = s.toCharArray();
        for(char c:charArrays) popValue(c);
        allPop();
    }


    public void popValue(char c){

        if(c == '(' || c =='+' || c == '-' || c == '*' || c == '%') push(c);
        else if(c == ')'){
                while(true){
                    char data = pop();
                    if(data =='(') {
                        break;
                    }
                    System.out.print(data);
                }
        }else {
            System.out.print(c);
        }
    }

    public void allPop(){
        while (top >= 0) {
            System.out.print(pop());
        }
    }



}
