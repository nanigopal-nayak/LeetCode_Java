 class TripletFinder 
 {
    public static void main(String[] args) 
    {
        // Array manually defined
        int[] arr = {1, 2, 3, 4, 5};
        
        // Target sum for triplets
        int target = 9;

        System.out.println("Triplets with sum " + target + " are:");
        
        // Check all possible triplets
        for (int i = 0; i < arr.length - 2; i++) 
        {
            for (int j = i + 1; j < arr.length - 1; j++) 
            {
                for (int k = j + 1; k < arr.length; k++) 
                {
                    if (arr[i] + arr[j] + arr[k] == target) 
                    {
                        System.out.println(arr[i] + ", " + arr[j] + ", " + arr[k]);
                    }
                }
            }
        }
    }
}
