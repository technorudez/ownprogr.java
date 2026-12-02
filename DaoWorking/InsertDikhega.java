package DaoWorking;

import DaoNaiDikhega.InsertNaiD;
import config.baarbaar;
import config.common;
import model.Usermodel;
import model.array;

public class InsertDikhega implements InsertNaiD {

    public array insert()
    {
        String name= common.check("Name", baarbaar.nmReg, baarbaar.nmErr);
        String number=common.check("number", baarbaar.numReg, baarbaar.numErr);
        Usermodel user= new Usermodel(baarbaar.id++,name,number);
        
        array da =new array();
        da.getArray().add(user);
        System.out.println("added successfully");
        return da;
    }

    public void display(array da)
    {
        if(da.getArray().isEmpty())
        {
            System.err.println("no record found.");   
        }
        else{
            for(Usermodel user:da.getArray()){
            System.out.println(user.getid() + " - " +user.getName()+ " - " +user.getNumber());
        } 
        }
    }

    

    
}