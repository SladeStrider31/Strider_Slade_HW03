import java.util.Scanner;

public class SafeInput
{
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        }
        while(retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int value;

        while(true)
        {
            System.out.print(prompt + ": ");

            if(pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine(); // clear buffer
                return value;
            }
            else
            {
                System.out.println("Invalid integer. Try again.");
                pipe.nextLine(); // trash invalid input
            }
        }
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double value;

        while(true)
        {
            System.out.print(prompt + ": ");

            if(pipe.hasNextDouble())
            {
                value = pipe.nextDouble();
                pipe.nextLine(); // clear buffer
                return value;
            }
            else
            {
                System.out.println("Invalid double. Try again.");
                pipe.nextLine(); // trash invalid input
            }
        }
    }

    public static int getRangedInt(Scanner pipe, String prompt,
                                   int low, int high)
    {
        int value;

        while(true)
        {
            value = getInt(pipe,
                    prompt + " [" + low + "-" + high + "]");

            if(value >= low && value <= high)
            {
                return value;
            }

            System.out.println("Value must be between "
                    + low + " and " + high + ".");
        }
    }

    public static double getRangedDouble(Scanner pipe,
                                         String prompt,
                                         double low,
                                         double high)
    {
        double value;

        while(true)
        {
            value = getDouble(pipe,
                    prompt + " [" + low + "-" + high + "]");

            if(value >= low && value <= high)
            {
                return value;
            }

            System.out.println("Value must be between "
                    + low + " and " + high + ".");
        }
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response;

        while(true)
        {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine();

            if(response.equalsIgnoreCase("Y") ||
                    response.equalsIgnoreCase("YES"))
            {
                return true;
            }

            if(response.equalsIgnoreCase("N") ||
                    response.equalsIgnoreCase("NO"))
            {
                return false;
            }

            System.out.println("Please enter Y, Yes, N, or No.");
        }
    }

    public static String getRegExString(Scanner pipe,
                                        String prompt,
                                        String regEx)
    {
        String input;

        while(true)
        {
            System.out.print(prompt + ": ");
            input = pipe.nextLine();

            if(input.matches(regEx))
            {
                return input;
            }

            System.out.println("Invalid format. Try again.");
        }
    }
}