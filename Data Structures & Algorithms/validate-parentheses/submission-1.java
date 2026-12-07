class Solution {
    public boolean isValid(String s) {
        Deque <Character> stack = new ArrayDeque<>();
        int i = 0;
        while (i < s.length()){
            if(s.charAt(i) == '['){
                stack.push(s.charAt(i));
            }else if(s.charAt(i) == ']'){
                Character t = stack.poll();
                if (t == null || t != '['){
                    return false;
                }
            }

            if(s.charAt(i) == '('){
                stack.push(s.charAt(i));
            }else if(s.charAt(i) == ')'){
                Character  t = stack.poll();
                if (t == null || t != '('){
                    return false;
                }
            }

            if(s.charAt(i) == '{'){
                stack.push(s.charAt(i));
            }else if(s.charAt(i) == '}'){
                Character t = stack.poll();
                if (t == null || t != '{'){
                    return false;
                }
            }
            i++;
        }
        if(!stack.isEmpty()){
            return false;
        }
        return true;
    }
}
