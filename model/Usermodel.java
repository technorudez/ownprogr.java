package model;

public class Usermodel {

    private int id;
    private String name;
    private String number;

    public Usermodel(int id,String name,String number)//constructor hai kyuki naam same

    {
        this.id = id;
        this.name = name;
        this.number = number;
    }

    public int getid()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getNumber()
    {
        return number;
    }

    
}


