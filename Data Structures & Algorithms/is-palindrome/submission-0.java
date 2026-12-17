class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll(" ","");
        System.out.println(s);
        int left = 0; int right = s.length()-1;

        boolean flag = true;

        while(left < right)
        {
            while(left < right  && ! isAlphaNum(s.charAt(left)))
                left++;

            while(right > left && ! isAlphaNum(s.charAt(right)))
                right--;
            System.out.println("index: "+left+" left: "+s.charAt(left)+" right: "+s.charAt(right));
            if(s.charAt(left) != s.charAt(right))
            {
                flag = false;
                break;
            }
            left++;
            right--;
        }

        return flag;
        
    }

    public boolean isAlphaNum(Character c)
    {
        return ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9'));
    }
}
