class Solution {
    private long gcd(long a , long b){
        while(b!=0){
            long temp = b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    private long lcm(long a , long b){
        return a*b/gcd(a,b);
    }
    public int nthUglyNumber(int nn, int aa, int bb, int cc) {
        long a = aa;
        long b = bb;
        long c=cc;
        long n = nn;
        long s = 0;
        long e = Integer.MAX_VALUE;
        while(s<e){
            long mid = s+(e-s)/2;
            long o = (mid/a)+(mid/b)+(mid/c)-(mid/lcm(a,b))-(mid/lcm(b,c))-(mid/lcm(a,c))+
            (mid/lcm(a,lcm(b,c)));

        // n(A U B U C) => n(A)+n(B)+n(C)-n(A N B) - ------- +n(ANBNC)
         if(o<n){
             s=mid+1;
         }
         else{
            e=mid;
         }
        }
    return (int)s;}
}