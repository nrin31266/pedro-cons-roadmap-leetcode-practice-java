package roadmap.stack;


import java.util.Stack;

public class ValidParentheses {


    class Solution {
        public boolean isValid(String s) {
            Stack<Character> stack = new Stack<>();

            for (char c: s.toCharArray()){
                if(c == '(' || c =='[' || c== '{'){
                    stack.push(c);
                }else{
                    if(stack.isEmpty()) return false;
                    Character top = stack.pop();
                    boolean wrong = false;
                    if(c == ')'){
                        wrong = top != '(';
                    }else if(c ==']'){
                        wrong = top != '[';
                    }else{
                        wrong = top != '{';
                    }
                    if(wrong){
                        return false;
                    }
                }
            }

            return stack.isEmpty();
        }
    }
}
