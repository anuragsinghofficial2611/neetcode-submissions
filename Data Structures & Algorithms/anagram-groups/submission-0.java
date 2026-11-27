class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<>();
        HashMap<String,List<String>> map = new HashMap<>();
        for(int i = 0; i < strs.length ; i++){
            // String s = Collections.sort(strs[i]);
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String s = new String(chars);
            List<String> l = new ArrayList<>();
            if(map.containsKey(s)) l = map.get(s);
            l.add(strs[i]);
            map.put(s,l);
        }
        for(Map.Entry<String,List<String>> entry : map.entrySet()){
            list.add(new ArrayList<>());
            List<String> l = entry.getValue();
            for(int i = 0; i < l.size() ; i++){
                list.get(list.size()-1).add(l.get(i));
            }
        }
        return list;
    }
}
