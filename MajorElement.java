class Find_Major_ele
{

	public static int findmajorele(int[]nums)
	{
		int candidate=0,count=0; 

		for(int num:nums)
		{
			if(count==0){
				candidate=num; 
			}
			count+=(candidate==num)?1:-1; 
		}
		return candidate;
	}
	public static void main(String[] args) 
	{
	   int []num1={3,2,3};
	   int []num2={2,2,3,1,1,2,2,2};

	   System.out.println("Major Element is:-"+findmajorele(num1));	
	   System.out.println("Major Element is:-"+findmajorele(num2));
	}
}