class Solution 
{
    public boolean isThree(int n) 
    {
        int root = (int) Math.sqrt(n);

        // Check if n is a perfect square
        if (root * root != n)
        {
            return false;
        }

        // Check if the square root is prime
        return isPrime(root);
    }

    private boolean isPrime(int num) 
    {
        if (num <= 1) return false;

        for (int i = 2; i <= Math.sqrt(num); i++) 
        {
            if (num % i == 0) return false;
        }
        return true;
    }
}