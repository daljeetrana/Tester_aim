package package1; // Assignment2: (((((10*3)+2)*4)-4)/2)

public class DayThreeAssignment2
{
    public int sum(int a, int b)  // Sum 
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
        DayThreeAssignment2 ob = new DayThreeAssignment2();

        // Expression: (((((10*3)+2)*4)-4)/2)
        int mul1 = ob.multi(10, 3);       // (10*3)
        int sum1 = ob.sum(mul1, 2);       // ((10*3)+2)
        int mul2 = ob.multi(sum1, 4);     // (((10*3)+2)*4)
        int sub1 = ob.sub(mul2, 4);       // ((((10*3)+2)*4)-4)
        int div1 = ob.div(sub1, 2);       // (((((10*3)+2)*4)-4)/2)

        System.out.println("Result for (((((10*3)+2)*4)-4)/2) = " + div1);
    }
}
