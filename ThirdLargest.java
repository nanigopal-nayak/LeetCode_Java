class ThirdLargest 
{
    public static void main(String[] args)
     {
        int[] arr = {5, 1, 9, 3, 7, 6};

        int first = 0;
        int second = 0;
        int third = 0;

        for(int num:arr)
        {
            if(num>first){
                third=second; 
                second=first;
                first=num;
            }else if(num>second && num<first){
                third=second;
                second=num;
            }else if(num>third && num<second){
                third=num;
            }
        }
        System.out.println(third);

    }
}