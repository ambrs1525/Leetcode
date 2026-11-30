class Solution {
    public String sortVowels(String s) {
        ArrayList<Character>list = new ArrayList<>();
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                list.add(ch);
            }
           
        }
          Collections.sort(list);

          StringBuilder ans = new StringBuilder();
        int j = 0;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||
               ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
                ans.append(list.get(j++));
            }
            else {
                ans.append(ch);
            }
        }

        return ans.toString();

    }
}