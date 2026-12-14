// Last updated: 14/12/2026, 20:38:36
1class Solution {
2    public int minSteps(String s, String t) {
3        HashMap<Character,Integer> map=new HashMap<>();
4        for(char x:s.toCharArray()){
5            map.put(x,map.getOrDefault(x,0)+1);
6        }
7        for(char x:t.toCharArray()){
8            if(map.containsKey(x)){
9                map.put(x,map.get(x)-1);
10            }
11            else{
12                map.put(x,-1);
13            }
14        }
15        int c=0;
16        for(int x:map.values()){
17            if(x>0){
18                c+=x;
19            }
20        }
21        return c;
22    }
23}