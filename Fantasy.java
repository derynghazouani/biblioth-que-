public class Fantasy extends Livre{
        private String typemagie;

    public Fantasy(int idliv,String tit,String aut,String typemagie){
        super(idliv, tit, aut);
        this.typemagie=typemagie;
    }

    public String getTypemagie() {
        return typemagie;
    }

    public void setTypemagie(String typemagie) {
        this.typemagie = typemagie;
    }

    
}
