package model;

import java.util.ArrayList;

public class array{
    private ArrayList<Usermodel> lst=new ArrayList<Usermodel>();// typecasting hai <integer>to sirf nteger valuesyaha sirf Usermodel ke object ka data 

    public ArrayList<Usermodel> getArray()//private tha to access kiya
    {
        return this.lst;
    }

}