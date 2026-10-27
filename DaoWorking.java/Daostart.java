package DaoWorking;

import config.Constant;


public class Daostart implements DaoInterface{
    public void ask(
        System.out.println("Enter choice:\n1.Insert\n2.View\n3.Exit");

        String choice = Constant.sc.nextLine();

        switch (choice) {
            case "1":
                System.out.println("insert operation..");
                d = dao.insert();
                break;
            case "2":
                System.out.println("view operation..");
                dao.display(d);
                break;    
            default:
                System.out.println("wrong input.");
                break;
        }
    )


}