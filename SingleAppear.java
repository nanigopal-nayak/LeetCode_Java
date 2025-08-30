class SingleAppear {

    public static int findsingleappear(int[] num) 
    {
        int result = 0;
        for (int n : num) 
        {
            result ^= n; 
        }
        return result;
    }

    public static void main(String[] args) {
        int []a = {1, 5, 5, 2, 1};
        int []b = {8, 8, 2};
        int []c = {9, 1, 9, 1};
        int []d = {1};

        System.out.println("SingleAppear is " + findsingleappear(a)); 
        System.out.println("SingleAppear is " + findsingleappear(b)); 
        System.out.println("SingleAppear is " + findsingleappear(c)); 
        System.out.println("SingleAppear is " + findsingleappear(d));
    }
}
