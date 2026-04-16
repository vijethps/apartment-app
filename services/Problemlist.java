package services;
import problems.*;
// import register.Serviceman;

import java.util.*;
public class Problemlist {
    ArrayList<Problem> al = new ArrayList<>();

    public void add(Problem p){
        al.add(p);
    }
    
    public void work(int cat){
        for(Problem p:al){
            if(p.category == cat){
               System.out.println(p.p_id);
               System.out.println(p.p_name);
               System.out.println(p.flatno);
            }
            break;
        }
    }
    
}
