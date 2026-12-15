
class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        //12,3,4,5#strings
        for(int i = 0 ; i < strs.size() ; i++)
        {
            sb.append(strs.get(i).length()).append(',');
        }
        sb.append('#');
        for(String str : strs)
        {
            sb.append(str);
        }

        return sb.toString();


    }

    public List<String> decode(String str) {
        //12,3,4,5,#strings

        List<String> result = new ArrayList<>();
        List<Integer> size = new ArrayList<>();

        int i = 0;

        while (str.charAt(i) != '#') {
            StringBuilder sb = new StringBuilder();
            while(str.charAt(i) != ',')
            {
                sb.append(str.charAt(i));
                i++;
            }
            size.add(Integer.parseInt(sb.toString()));
            i++;
        }
        i++;
        for(int s : size)
        {
            result.add(str.substring(i, i+s));
            i = i+s;
        }

        return result;

    }
}
