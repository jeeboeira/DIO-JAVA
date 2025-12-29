package controleFluxo;

import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        Scanner terminal = new Scanner(System.in);
        System.out.print("Insert the first parameter: ");
        int firstParameter = terminal.nextInt();
        System.out.print("Insert the second parameter: ");
        int secondParameter = terminal.nextInt();

        try {
            // Calls the method with the counting logic
            count(firstParameter, secondParameter);
        } catch (ParametrosInvalidosException e) {
            System.out.println(e.getMessage());
        }
        terminal.close();
    }

    static void count (int firstParameter, int secondParameter) throws ParametrosInvalidosException {
        if (firstParameter > secondParameter){
            throw new ParametrosInvalidosException();
        } else {
            int counting = secondParameter - firstParameter;
            for (int i=0; i < counting; i++) {
                System.out.printf("Printing number %d%n", i+1);
            }
        }
    }
}
