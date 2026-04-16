package services;
import java.util.*;
public class Statuslist {
       HashMap <Integer,String> sl = new HashMap<>();

    public void add(int id,String status){
              sl.put(id, status);
       }

    public void check(int id){
        if(sl.containsKey(id)){
            System.out.println(sl.get(id));
        }
        else{
            System.out.print("waiting for serviceman");
        }
    }
}
