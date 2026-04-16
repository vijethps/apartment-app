package register;

public class Resident extends Register {
    private String flatno;
    public Resident(int r_id,String r_name,long r_mno,String r_mail,String flatno){
        super(r_name, r_id, r_mno, r_mail);
        this.flatno = flatno;
    }
    public String getflatno(){
        return flatno;
    }

    public String getname(){
        return name;
    }
    public int getid(){
        return id;
    }
    public long getmno(){
        return mobile_no;
    }
    public String getmail(){
           return mail;
    }
   
}
