/* My first intuition --> Brute Force
class Solution
{
    public int majorityElement(int[] nums)
    {
        int n = nums.length;

        for(int i = 0; i < n; i++)
        {
            int count = 0;

            for(int j = 0; j < n; j++)
            {
                if (nums[j] == nums[i])
                    count++;
            }

            if (count > n / 2)
                return nums[i];
        }

        return -1;
    }
}
*/


/* MOORE'S VOTING ALGORITHM --> OPTIMAL TIME COMPLEXITY
    Other thought out ways which take more time -->
    1.Sort the array and the element at the n/2th spot will be the majority  element.
    2. Hashing
*/

class MajorityElement1
{
    public int majorityElement(int[] nums)
    {
        int n = nums.length;
        int candidate = nums[0];
        int count = 0;

        for(int i : nums)
        {
            if(i == candidate)
                count++;

            else
                count--;

            if(count == 0)
            {
                candidate = i;
                count++;
            }

        }

        int freq = 0;

        for(int i : nums)
        {
            if(i == candidate)
                freq++;

        }
            if(freq > (n /2))
                return candidate;

            else
                return -1;

    }
}
