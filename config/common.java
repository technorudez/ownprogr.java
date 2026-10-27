package config;
import config.baarbaar;

public class common {

    public static String check(String label,String regex,String err)
    {
        while (True) {
            System.out.println("enter"+label);
            String sab = Constant.sc.nextLine();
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