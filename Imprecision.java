/** 
 * Program to shpw imprecision
 * @author Nathan Barno
 * @version v1.0
 * @since 9/7/2025
 */
public class Imprecision {
    public static void main(String[] args) {
        double x = 1.23456789E204;
        double y,z;
        y=1/x;
        z=x * y;

        System.out.println("The value of x is: " + x);
        System.out.println("The value of y (1/x) is: " + y);
        System.out.println("The value of z (x*y) is: " + z);
        System.out.println("The value of 1 - z is: " + (1 - z));
    }
}
     

       