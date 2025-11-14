import java.util.Scanner;

public class SafeInput {
    /**
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do
        {
            System.out.print("\n" +prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        }while(retString.length() == 0);

        return retString;

    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int retInt = 0;
        String trash;
        boolean done = false;
        do
        {
            System.out.print("\n" +prompt + ": ");
            if (pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine();
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println(trash + " is an invalid input!");
            }
        }while (!done);
        return retInt;
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double retDouble = 0;
        String trash;
        boolean done = false;
        do
        {
            System.out.print("\n" +prompt + ": ");
            if (pipe.hasNextDouble())
            {
                retDouble = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println(trash + " is an invalid input!");
            }
        }while (!done);
        return retDouble;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retInt;
        boolean done = false;
        do
        {
            retInt = getInt(pipe, prompt);
            if (retInt >= low && retInt <= high)
            {
                done = true;
            }
            else
            {
                System.out.println(retInt + " is not between " + low + " and " + high);
            }
        }while (!done);
        return retInt;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retDouble;
        boolean done = false;
        do
        {
            retDouble = getDouble(pipe, prompt);
            if (retDouble >= low && retDouble <= high)
            {
                done = true;
            }
            else
            {
                System.out.println(retDouble + " is not between " + low + " and " + high);
            }
        }while (!done);
        return retDouble;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String userString;
        boolean done = false;

        do {
            userString = getNonZeroLenString(pipe, prompt);

            if (userString.equalsIgnoreCase("Y") || userString.equalsIgnoreCase("N"))
            {
                done = true;
            }else
            {
                System.out.println("You must input Y/N!");
            }
        }while (!done);
        return userString.equalsIgnoreCase("Y");
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String retString;
        boolean done = false;
        do {
            retString = getNonZeroLenString(pipe,prompt);
            if (retString.matches(regEx))
            {
                done = true;
            }
            else
            {
                System.out.println(retString + " must match the pattern " + regEx);
            }
        }while (!done);
        return retString;
    }

    public static void prettyHeader(String msg)
    {
        int msgLength = msg.length();
        int padding = 60 - msgLength - 6;

        for (int i = 1; i <= 60; i++)
        {
            System.out.print("*");
        }

        System.out.println();

        for (int i = 1; i <= 3; i++)
        {
            System.out.print("*");
        }

        for (int i = 1; i <= padding/2; i++)
        {
            System.out.print(" ");
        }

        System.out.print(msg);

        for (int i = 1; i <= padding/2; i++)
        {
            System.out.print(" ");
        }

        for (int i = 1; i <= 3; i++)
        {
            System.out.print("*");
        }

        System.out.println();

        for (int i = 1; i <= 60; i++)
        {
            System.out.print("*");
        }
    }
}
