public class Adventure extends Livre {
         private String lieup;
         private String typead;
 public Adventure(int idliv,String tit,String aut,String lieup,String typead){
    super(idliv, tit, aut);
    this.lieup=lieup;
    this.typead=typead;

         }
public String getLieup() {
    return lieup;
}
public void setLieup(String lieup) {
    this.lieup = lieup;
}
public String getTypea() {
    return typead;
}
public void setTypead(String typead) {
    this.typead = typead;
}
         
}
