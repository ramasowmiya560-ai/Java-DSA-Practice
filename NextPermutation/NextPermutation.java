public class NextPermutation
{

public static void nextPermutation(int[] nums)
{
int n= nums.length;
int index= -1;

//to find the pivot

for(int i=n-2; i>=0;i--)
{
if(nums[i]<nums[i+1])
{
index=i;
break;					//once the if loop gets executed the for loop terminates due to " break "
}
}


//if pivot does not exist (i.e)the method is in descending order 
if(index==-1)
{
reverse(nums, 0, n-1);
return ;
} 


//to find the element just greater than pivot throughout its right


 for(int j=n-1;j>index;j--)
{
if(nums[j]>nums[index])
{
swap(nums, j, index);
break;					// here once the if method gets executed the method terminates due to " return "

}
}


//reverse the suffix values
reverse(nums, index+1, n-1);






}
private static void swap(int[] nums, int i , int j)
{


int temp = nums[i];
nums[i] = nums[j];
nums[j] = temp;


}



private static void reverse(int[] nums, int i , int j)
{
while(i<j)
{
swap(nums, i, j)
;
i++;
j--;}}


public static void main(String[] args)
{
    int nums[] = {1,2,3,4,5};
    nextPermutation(nums);


    for(int i=0;i<nums.length;i++)
    {
        System.out.print(nums[i]+" ");
    }
    

}
}