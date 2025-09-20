public class BubbleSort 
{
    public static void Bubble(int []A)
    {
        int temp = 0;
        for (int i = 0; i < A.length; i++) 
        {
            for (int j = i + 1; j < A.length; j++) 
            {
                if (A[i] > A[j]) 
                {
                    temp = A[i];
                    A[i] = A[j];
                    A[j] = temp;
                }
            }
        }
        for (int i = 0; i < A.length; i++) 
        {
            System.out.println(A[i] + "\t");
        }
    }
    public static void main(String[] args) 
    {
       int[] arr = {25,12,56,24,49,60};
       Bubble(arr); 
    }
}
