// Last updated: 14/12/2026, 14:31:43
1class Solution {
2    public List<List<String>> groupAnagrams(String[] strs) {
3        HashMap<String,ArrayList<String>> map=new HashMap<>();
4        for(String x:strs){
5              char arr[]=x.toCharArray();
6              Arrays.sort(arr);
7              String t=new String(arr);
8              if(!map.containsKey(t)){
9                map.put(t,new ArrayList<>());
10              }
11              map.get(t).add(x);
12        }
13        List<List<String>> ans=new ArrayList<>();
14        for(ArrayList<String> x:map.values()){
15            if(!x.isEmpty()){
16               ans.add(new ArrayList<>(x));
17            }
18        }
19        return ans;
20    }
21}