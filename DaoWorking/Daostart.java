package DaoWorking;

import DaoNaiDikhega.DaoInterface;
import DaoNaiDikhega.InsertNaiD;
import config.baarbaar;
import model.array;

public class Daostart implements DaoInterface{
    array d=null;
    public void ask(){
        System.out.println("Enter choice:\n1.Insert\n2.View\n3.Exit");
        InsertNaiD cc=new InsertDikhega();
        String choice = baarbaar.sc.nextLine();
        
        switch (choice) {
            case "1":
                System.out.println("insert operation..");
                d=cc.insert();
                System.out.println(d.getArray().get(0).getName());
                break;
            case "2":
                System.out.println("view operation..");
                cc.display(d);
                break;    
            default:
                System.out.println("wrong input.");
                break;
        }
        ask();
    }
    


}