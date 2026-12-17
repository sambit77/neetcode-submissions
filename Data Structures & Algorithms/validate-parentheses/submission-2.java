//import java.util.*;
class Solution {
    public boolean isValid(String s) {
        HashMap<Character,Character> closeToOpen = new HashMap<>();
        closeToOpen.put(']','[');
        closeToOpen.put('}','{');
        closeToOpen.put(')', '(');

        Stack<Character> stack = new Stack<>();
        for(int i = 0 ; i < s.length() ; i++)
        {
            char ch = s.charAt(i);
            if(closeToOpen.containsKey(ch))
            {
                //closing bracket
                if( !stack.isEmpty() && stack.peek() == closeToOpen.get(ch))
                    stack.pop();
                else
                    return false;
            }
            else
            {
                //opening bracket put it
                stack.push(ch);

            }
        }

        return stack.isEmpty();
    }
}
