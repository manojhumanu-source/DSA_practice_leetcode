class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> m= new LinkedHashMap();
        for(String x: strs){
            char[] ch =x.toCharArray();
            Arrays.sort(ch);
            String s1= new String(ch);
            m.putIfAbsent(s1,new ArrayList<>());
            m.get(s1).add(x);
        }
        return new ArrayList<>(m.values());
        
    }
}