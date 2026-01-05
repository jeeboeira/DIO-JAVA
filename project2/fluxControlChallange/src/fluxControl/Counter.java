package fluxControl;

import java.util.Scanner;

public class Counter {
    public static void main(String[] args) {
        Scanner terminal = new Scanner(System.in);
        System.out.print("Insert the first parameter: ");
        int firstParameter = terminal.nextInt();
        System.out.print("Insert the second parameter: ");
        int secondParameter = terminal.nextInt();

        try {
            // Calls the method with the counting logic
            count(firstParameter, secondParameter);
        } catch (MyInvalidParametersException e) {
            System.out.println(e.getMessage());
        }
        terminal.close();
    }

    static void count (int firstParameter, int secondParameter) throws MyInvalidParametersException {
        if (firstParameter > secondParameter){
            throw new MyInvalidParametersException();
        } else {
            int counting = secondParameter - firstParameter;
            for (int i=0; i < counting; i++) {
                System.out.printf("Printing number %d%n", i+1);
            }
        }
    }
}
