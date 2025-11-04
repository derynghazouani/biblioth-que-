public class Romance extends Livre {
    private String genreromance;
    public Romance(int idliv,String tit,String aut,String genreromance){
        super(idliv, tit, aut);
        this.genreromance=genreromance;}
    public String getGenreromance() {
        return genreromance;
    }
    public void setGenreromance(String genreromance) {
        this.genreromance = genreromance;
    }
   
    
}
