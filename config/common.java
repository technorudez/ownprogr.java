package config;

public class common {

    public static String check(String label,String regex,String err)
    {
        while (true) {
            System.out.println("enter"+label);
            String sab = baarbaar.sc.nextLine();
            if(!sab.matches(regex))//direct method hai no need to import re
            {
                System.err.println(err);
            }
            else{
                return sab;
            }


        }
    }
}