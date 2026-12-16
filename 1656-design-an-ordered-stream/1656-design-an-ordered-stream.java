class OrderedStream {
        int ptr;
        HashMap<Integer,String> mp;
    public OrderedStream(int n) {
        mp=new HashMap<>();
        ptr=1;
    }
    
    public List<String> insert(int idKey, String value) {
        mp.put(idKey,value);
        List<String> list=new ArrayList<>();
        while(mp.containsKey(ptr)){
             list.add(mp.get(ptr));
            ptr++;
        }
        return list;
    }
}

/**
 * Your OrderedStream object will be instantiated and called as such:
 * OrderedStream obj = new OrderedStream(n);
 * List<String> param_1 = obj.insert(idKey,value);
 */