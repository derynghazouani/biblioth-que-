import java.time.LocalDate;

public class Emprunt {
    private int idemp;
    private int idliv;      
    private int idadh;   
    private LocalDate datee;
    private LocalDate dater;
    private boolean prolong;
    public Emprunt(int idemp,int idliv,int idadh,LocalDate datee,LocalDate dater,boolean prolong){
        this.idemp=idemp;
        this.idliv=idliv;
        this.idadh=idadh;
        this.datee=datee;
        this.dater=dater;
        this.prolong=prolong;
    }
    public int getIdemp() {
        return idemp;
    }
    public void setIdemp(int idemp) {
        this.idemp = idemp;
    }
    public int getIdLiv() {
        return idliv;
    }
    public void setIdLiv(int idLiv) {
        this.idliv = idLiv;
    }
    public int getIdadh() {
        return idadh;
    }
    public void setIdadh(int idadh) {
        this.idadh = idadh;
    }
    public LocalDate getDatee() {
        return datee;
    }
    public void setDatee(LocalDate datee) {
        this.datee = datee;
    }
    public LocalDate getDater() {
        return dater;
    }
    public void setDater(LocalDate dater) {
        this.dater = dater;
    }
    public boolean isProlong() {
        return prolong;
    }
    public void setProlong(boolean prolong) {
        this.prolong = prolong;
    }
    public void prolong(int jours){
        if(!prolong){
            this.dater=this.dater.plusDays(jours);
            this.prolong=true;
            System.out.println("date prolongee");

        }
        else{
            System.out.println("date deja emprunt");

        }
    }
    @Override
    public String toString(){
          return"id emprunt"+idemp+"idliv"+idliv+"idadh"+idadh+"dateretour"+dater+"datee"+datee+"prolongation"+prolong;
    }

}

