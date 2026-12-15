class Solution {
    public boolean isAnagram(String s, String t) {
        boolean flag = true;
        if(s.length() != t.length())
        {
            return false;
        }

        char[] crr = new char[27];

        for(int i = 0 ; i < s.length() ; i++)
        {
            int index = (int) s.charAt(i);
            index = index-97;
            crr[index]++;
        }

        for(int i = 0 ; i < t.length() ; i++)
        {
            int index = (int) t.charAt(i);
            index = index-97;
            crr[index]--;
        }

        for(int i = 0 ; i < crr.length ; i++)
        {
            if(crr[i] != 0)
            {
                flag = false;
                break;
            }
        }



        return flag;
        

    }
}
