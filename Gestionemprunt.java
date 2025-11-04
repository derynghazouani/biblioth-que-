import java.time.LocalDate;
import java.util.ArrayList;
public class Gestionemprunt{
     public ArrayList<Emprunt> emprunt;
public Gestionemprunt(){
        this.emprunt=new ArrayList<>();
    }
public ArrayList<Emprunt> getEmprunt() {
        return emprunt;
    }
public void setEmprunt(ArrayList<Emprunt> emprunt) {
        this.emprunt = emprunt;
    }
public void ajouteremprunt(int idemp,int idliv,int idadh,LocalDate datee,LocalDate dater,boolean prolong){
        for(Emprunt i:emprunt){
            if(i.getIdemp()==idemp){
                System.out.println("emprunt existe deja");
            }
        }
        
        Emprunt empr=new Emprunt(idemp, idliv, idadh, datee, dater, prolong);
        emprunt.add(empr);
    }

public Boolean trouveremprunt(int idemp){
       for(Emprunt i:emprunt){
        if(i.getIdemp()==idemp){
            return true;
        }

       }
    return false;   
}
public void supprimer(int idemp){
    for(Emprunt i:emprunt){
        if(i.getIdemp()==idemp){
            emprunt.remove(i);
        }

    }
    
}}
