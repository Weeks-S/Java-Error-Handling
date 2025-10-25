public class Main {
    public static void main(String[] args) throws Exception {
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        int a = 8;
        int b = 0;

     try {
         for ( int i = 0; i <= arr.length; i++ ) {
             if(i == arr.length){
                 throw new IndexOutOfBoundsException("Index out of bounds");
             }
             System.out.print(a / arr[i] + " ");
             System.out.println(arr[i]);
         }
     } catch (ArithmeticException e) {
         System.out.println(e.getMessage());
     } catch (IndexOutOfBoundsException e) {
         System.out.println(e.getMessage());
     }
     finally {
         System.out.println("Program finished");
     }

        System.out.println("Next Program!!");
    }
}
