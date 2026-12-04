class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<>();
        HashMap<String,List<String>> map = new HashMap<>();
        for(String s:strs){
            char[] c = s.toCharArray();
            Arrays.sort(c);
            String key = new String(c);
            if(map.containsKey(key)){
                map.get(key).add(s);
            } else {
                List<String> liststr = new ArrayList<>();
                liststr.add(s);
                map.put(key,liststr);            
            }
        }
        list.addAll(map.values());
        return list;
    }
}
