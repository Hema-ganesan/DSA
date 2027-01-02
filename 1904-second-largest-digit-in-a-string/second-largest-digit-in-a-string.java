class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> bry=new HashSet<>();
        for(int i=0;i<s.length();i++)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                bry.add(s.charAt(i)-'0');
            }
        }
        int[] hb=new int[bry.size()];
        int j=0;
        for(int i:bry)
        {
            hb[j++]=i;
        }
        int sec=findsec(hb);
        return sec;
    }
    public int findsec(int[] hb)
    {
        int lar=-1;
        int sec=-1;
        for(int i=0;i<hb.length;i++)
        {
            if(hb[i]>lar)
            {
                sec=lar;
                lar=hb[i];
            }
            else if(hb[i]>sec && lar>hb[i])
            {
                sec=hb[i];
            }
        }
        return sec;
    }
}