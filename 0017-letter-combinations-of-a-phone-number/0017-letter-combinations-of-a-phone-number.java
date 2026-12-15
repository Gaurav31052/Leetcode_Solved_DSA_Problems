class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        HashMap<Integer, String> hash = new HashMap<>();
        hash.put(0,"");
        hash.put(1,"");
        hash.put(2,"abc");
        hash.put(3,"def");
        hash.put(4,"ghi");
        hash.put(5,"jkl");
        hash.put(6,"mno");
        hash.put(7,"pqrs");
        hash.put(8,"tuv");
        hash.put(9,"wxyz");

        backtrack(digits,0,hash,res,new StringBuilder());
        return res;
    }

    public void backtrack(String digit, int index,HashMap<Integer, String> h, List<String> res, StringBuilder curr ){
        if(index == digit.length()){
            res.add(curr.toString());
            return;
        }

        String letter = h.get(digit.charAt(index)-'0');

        for(int i=0; i<letter.length();i++){
            curr.append(letter.charAt(i));

            backtrack(digit,index+1,h,res,curr);

            curr.deleteCharAt(curr.length()-1);

        }
    }
}