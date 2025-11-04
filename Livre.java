 public abstract  class Livre{
    int idliv;
    String tit;
    String aut;
    
   public Livre(int idliv,String tit,String aut){
    this.idliv=idliv;
    this.aut=aut;
    this.tit=tit;
    
   }
public int getIdliv() {
    return idliv;
}
public void setIdliv(int idliv) {
    this.idliv = idliv;
}
public String getTit() {
    return tit;
}
public void setTit(String tit) {
    this.tit = tit;
}
public String getAut() {
    return aut;
}
public void setAut(String aut) {
    this.aut = aut;
}

    @Override
    public String toString() {
        return "idliv:"+idliv+"tit:"+tit+"auteur:"+aut;
    }

  
}