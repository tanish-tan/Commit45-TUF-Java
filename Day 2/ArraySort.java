/*

Sort an array of 0's 1's and 2's

*/

class Solution
{
    public void sortZeroOneTwo(int[] nums)
    {
        int countz = 0;
        int counto = 0;
        int countt = 0;

        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] == 0)
                countz++;

            else if(nums[i] == 1)
                counto++;

            else if(nums[i] == 2)
                countt++;
        }
        int pos = 0;

        for(int i = 0; i < countz; i++)
        {
            nums[i] = 0;
            pos++;
        }



        for(int i = pos; i < (countz + counto); i++)
        {
            nums[i] = 1;
            pos++;
        }

        for(int i = pos; i < nums.length; i++)
            nums[i] = 2;

    }
}
