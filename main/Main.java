package main;
import problems.*;
import register.*;
import services.*;
import java.util.*;
public class Main {
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        Resident r = null;
        Serviceman s = null;
        Problem p = null;
        ServicemanList sr = new ServicemanList();
        Problemlist pl = new Problemlist();
        Statuslist sl = new Statuslist();
        while(true){
            System.out.println("1 for resident register");
            System.err.println("2 for service man register");
            System.out.println("3 for complain problems");
            System.out.println("4 for service man work");
            System.out.println("5 for check status");
            System.out.println("6 for feed back");
            System.out.println("7 for exist");
            int n = scan.nextInt();
            switch(n){
                case 1:
                    System.out.println("enter your id");
                    int id = scan.nextInt();
                    System.out.println("enter your name");
                    String name = scan.next();
                    System.out.println("enter your mobile number");
                    long mno = scan.nextLong();
                    System.out.println("enter your mail id");
                    String mail = scan.next();
                    System.out.println("enter your flat no");
                    String fno = scan.next();
                    r = new Resident(id,name,mno,mail,fno);
                    break;
                case 2:
                    System.out.println("enter your id");
                    int sid = scan.nextInt();
                    System.out.println("enter your name");
                    String sname = scan.next();
                    System.out.println("enter your mobile number");
                    long smno = scan.nextLong();
                    System.out.println("enter your mail id");
                    String smail = scan.next();
                    System.out.println("category");
                    System.out.println("1 for cook");
                    System.out.println("2 for plumber");
                    System.out.println("3 for electrision");
                    int cat = scan.nextInt();
                    s = new Serviceman(sid,sname,smno,smail,cat);
                    sr.add(s);
                    break;
                case 3:
                    System.out.println("enter your problem id");
                    int pid = scan.nextInt();
                    System.out.println("enter your problem");
                    String pname = scan.nextLine();
                    System.out.println("enter your flat no");
                    String pflatno = scan.next();
                    System.out.println("enter your problem category");
                    System.out.println("1 for cook");
                    System.out.println("2 for plumber");
                    System.out.println("3 for electrision");
                    int pcat = scan.nextInt();
                    p = new Problem(pid,pname,pflatno,pcat);
                    pl.add(p);
                    break;
                case 4:
                    System.out.println("1 for cook");
                    System.out.println("2 for plumber");
                    System.out.println("3 for electrision");
                    int plcat = scan.nextInt();
                    pl.work(plcat);
                    System.out.println("enter the problem id");
                    int problemid = scan.nextInt();
                    System.out.println("enter the status");
                    String status = scan.next();
                    sl.add(problemid, status);
                    break;
                case 5:
                    System.out.println("enter your problem id");
                    int proid = scan.nextInt();
                    sl.check(proid);
                case 6:
                    System.out.println("enter your feedback");
                    String fb = scan.next();
                    break;
                case 7:
                    return;
            }
        }
    }
}
