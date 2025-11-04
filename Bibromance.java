import java.util.ArrayList;

public class Bibromance implements BIB {
    public ArrayList<Romance> livre;


public Bibromance(ArrayList<Romance> livre){
    this.livre=livre;
}


public ArrayList<Romance> getLivre() {
    return livre;
}


public void setLivre(ArrayList<Romance> livre) {
    this.livre = livre;
}
public void ajouterliv(int idliv,String tit,String aut,String genreromance){
   for (Romance  i : livre) {
    if(i.getIdliv()==idliv){
        System.out.println("erreur livre existe deja");
        break;
    }
    else{ 
    Romance liv= new Romance(idliv, tit, aut,genreromance);
    livre.add(liv);}
       
   }}
   @Override
public void afficher(){
 for(Romance i:livre){
                 System.out.println(i);

 }
}@Override
public Boolean trouverliv(int idliv){
    for(Romance i:livre){
        if(i.getIdliv()==idliv){
            return true;
        }
       
    }

    return false;
}@Override
public void modifiertit(int idliv,String tit){
    for(Romance i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;
        }
       else if(i.getIdliv()==idliv){
            i.setTit(tit);
            break;
        }
        

}


}
@Override
public void modifieraut(int idliv,String aut){
    for(Romance i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;
        }
       else if(i.getIdliv()==idliv){
            i.setAut(aut);
        }

}
System.out.println("erreur livre nexiste pas");
}

public void modifiergenre(int idliv,String genreromance){
    for(Romance i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;
        }
       else if(i.getIdliv()==idliv){
            i.setGenreromance(genreromance);
        }

}
System.out.println("erreur livre nexiste pas");
}@Override
public void supprimerliv(int idliv){
    for(Romance i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;
        }
      else  if(i.getIdliv()==idliv){
            livre.remove(i);
}
    }

}
}


