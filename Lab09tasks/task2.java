public class task2{
    public static <T extends Number> double reciprocal(T num)
    {
        return 1.0 / num.doubleValue();
    }
    public static <T extends Number> double fractionalPart(T num)
    {
        return num.doubleValue() - Math.floor(num.doubleValue());
    }
    public static <T extends Number, U extends Number> boolean areAbsoluteValuesEqual(T num1, U num2)
    {
        return Math.abs(num1.doubleValue()) == Math.abs(num2.doubleValue());
    }   
    public static void main(String[] args) 
    {
        System.out.println("Reciprocal of 5: " + reciprocal(5));
        System.out.println("Fractional part of 5.75: " + fractionalPart(5.75));
        System.out.println("Are absolute values of -3 and 3 equal? " + areAbsoluteValuesEqual(-3, 3));
    }

}