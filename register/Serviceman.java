package register;

public class Serviceman extends Register {
    private int s_role;
    public Serviceman(int s_id,String s_name,long s_mno,String s_mail,int s_role){
        super(s_name,s_id,s_mno,s_mail);
        this.s_role = s_role;
    }
    public int getrole(){
        return s_role;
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
