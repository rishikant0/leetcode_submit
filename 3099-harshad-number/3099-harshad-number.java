class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int n) {
         int sum =0;
        int ptx = n;
        while(ptx > 0){
            int ptr = ptx%10;
          ptx =   ptx/10;
            sum = sum + ptr;
        }
      if(n%sum == 0){
        return sum;
      }
      return -1;
    }
}