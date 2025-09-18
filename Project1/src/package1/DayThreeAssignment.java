package package1; // Assignment1: (((((10+2)+2)-2)*2)/2)

public class DayThreeAssignment {

    public int sum(int a, int b)  //Sum 
    {
        int c = a + b;
        System.out.println("Result of sum is " + c);
        return c;
    }
    public int sub(int m, int n) // Sub
    {
        int result = m - n;
        System.out.println("Result of sub is " + result);
        return result;
    }
    public int multi(int a1, int a2) // Multiply
    {
        int a3 = a1 * a2;
        System.out.println("Result of multi is " + a3);
        return a3;
    }
    public int div(int a1, int a2) // Division
    {
        int result = a1 / a2;
        System.out.println("Result of div is " + result);
        return result;
    }
    public static void main(String[] args) {
        DayThreeAssignment ob = new DayThreeAssignment();

        int sum1 = ob.sum(10, 2);        // (10+2)
        int sum2 = ob.sum(sum1, 2);      // ((10+2)+2)
        int sub1 = ob.sub(sum2, 2);      // (((10+2)+2)-2)
        int mul1 = ob.multi(sub1, 2);    // ((((10+2)+2)-2)*2)
        int div1 = ob.div(mul1, 2);      // (((((10+2)+2)-2)*2)/2)

        System.out.println("Result for (((((10+2)+2)-2)*2)/2)  = " + div1);
    }
}
