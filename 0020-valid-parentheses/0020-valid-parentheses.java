class Solution {
    public boolean isValid(String s) 
    {
        Stack<Character> st = new Stack<>();

        for(int i = 0 ; i < s.length() ; i++)
        {
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '[')
            {
                st.push(s.charAt(i));
            }
            else
            {
                if(st.isEmpty())
                {
                    return false;
                }
                if(!st.isEmpty())
                {
                    char ch = st.pop();
                    if(s.charAt(i) == ')' && ch == '(')
                    {
                        continue;
                    }
                    else if(s.charAt(i) == '}' && ch == '{')
                    {
                        continue;
                    }
                    else if(s.charAt(i) == ']' && ch == '[')
                    {
                        continue;
                    }
                    else
                    {
                        return false;
                    }
                }
            }
            
        }     
        return st.isEmpty();
    }
}