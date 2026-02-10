public class Main {
    public static void main(String[] args)
    {
        int intOperandA = 36;
        int intOperandB = 18;

        double doubleOperandA = 3.50;
        double doubleOperandB = 4.50;

        int intSum = intOperandA + intOperandB;
        int intProduct = intOperandA * intOperandB;
        int intQuotient = intOperandA / intOperandB;
        int intModulo = intOperandA % intOperandB;
        int intDifference = intOperandA - intOperandB;

        double doubleDifference = doubleOperandA - doubleOperandB;
        double doubleQuotient = doubleOperandA / doubleOperandB;
        double doubleModulo = doubleOperandA % doubleOperandB;
        double doubleProduct = doubleOperandA * doubleOperandB;
        double doubleSum = doubleOperandA + doubleOperandB;

        System.out.println("The sum using ints of " + intOperandA + " " + intOperandB +" is " + intSum);
        System.out.println("The difference using ints of " + intOperandA + " " + intOperandB +" is " + intDifference);
        System.out.println("The quotient using ints of " + intOperandA + " " + intOperandB +" is " + intQuotient);
        System.out.println("The product using ints of " + intOperandA + " " + intOperandB +" is " + intProduct);
        System.out.println("The modulo using ints of " + intOperandA + " " + intOperandB +" is " + intModulo);
        System.out.println("\n");
        System.out.println("The sum using doubles of " + doubleOperandA + " " + doubleOperandB +" is " + doubleSum);
        System.out.println("The difference using doubles of " + doubleOperandA + " " + doubleOperandB +" is " + doubleDifference);
        System.out.println("The quotient using doubles of " + doubleOperandA + " " + doubleOperandB +" is " + doubleQuotient);
        System.out.println("The product using doubles of " + doubleOperandA + " " + doubleOperandB +" is " + doubleProduct);
        System.out.println("The modulo using doubles of " + doubleOperandA + " " + doubleOperandB +" is " + doubleModulo);

    }

}
