class Solution {
    public int countDigits(int num) {
        
        int original = num;
        int count= 0 ;

        while (num != 0)
        {
            //Extract last digit
            int digit = num % 10 ;

            if(original % digit == 0)
            {
                 count++;
            }

            num = num / 10 ;
       
        }
        return count ;


    }
}