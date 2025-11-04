public class assignment {
    public static void main(String[] args) {
        int a = 10, b = 5;

        // i) (a << 2) + (b >> 2) 
        
        int result1 = (a << 2) + (b >> 2);

        // ii) (a) || (b > 0)
      
        boolean result2 = (a != 0) || (b > 0);

        // iii) (a + b * 100) / 10
        int result3 = (a + b * 100) / 10;

        // iv) a & b
        int result4 = a & b;

        // Display the results
        System.out.println("i) (a << 2) + (b >> 2) = " + result1);
        System.out.println("ii) (a) || (b > 0) = " + result2);
        System.out.println("iii) (a + b * 100) / 10 = " + result3);
        System.out.println("iv) a & b = " + result4);
    }
}
