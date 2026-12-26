class TopVotedCandidate{
    int[] times;
    int[] ans;
    public TopVotedCandidate(int[] persons, int[] times) {
       this.times=times;
       ans=new int[persons.length];
       int max=0,leader=-1;
       HashMap<Integer,Integer> map=new HashMap<>();
       for(int i=0;i<persons.length;i++){
        int p=persons[i];
        map.put(p,map.getOrDefault(p,0)+1);
        if(map.get(p)>=max){
            max=map.get(p);
            leader=p;
        }
        ans[i]=leader;
       } 
    }
    public int q(int t) {
        int l=0,r=times.length-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(times[mid]<=t)
            l=mid+1;
            else
            r=mid-1;
        }
        return ans[r];
    }
}

/**
 * Your TopVotedCandidate object will be instantiated and called as such:
 * TopVotedCandidate obj = new TopVotedCandidate(persons, times);
 * int param_1 = obj.q(t);
 */