import java.util.ArrayList;
public class Bibadventure implements BIB{


    public ArrayList<Adventure> livre;


public Bibadventure(ArrayList<Adventure> livre){
    this.livre=livre;
}


public ArrayList<Adventure> getLivre() {
    return livre;
}


public void setLivre(ArrayList<Adventure> livre) {
    this.livre = livre;
}
public void ajouterliv(int idliv,String tit,String aut,String lieup,String typead){
   for (Adventure  i : livre) {
    if(i.getIdliv()==idliv){
        System.out.println("erreur livre existe deja");
        break;
    }
    else{ 
    Adventure liv= new Adventure(idliv, tit, aut,lieup,typead);
    livre.add(liv);}
       
   }}
   @Override
public void afficher(){
 for(Adventure i:livre){
                 System.out.println(i);

 }
}
@Override
public Boolean trouverliv(int idliv){
    for(Adventure i:livre){
        if(i.getIdliv()==idliv){
            return true;
        }
       
    }

    return false;
}
@Override
public void modifiertit(int idliv,String tit){
    for(Adventure i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;
        }
       else if(i.getIdliv()==idliv){
            i.setTit(tit);
            break;
        }
        

}

System.out.println("erreur livre nexiste pas");
}
@Override
public void modifieraut(int idliv,String aut){
    for(Adventure i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;
        }
        else if(i.getIdliv()==idliv){
            i.setAut(aut);
        }

}

}

public void modifiertypemagie(int idliv,String lieup){
    for(Adventure i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;
        }
       else if(i.getIdliv()==idliv){
            i.setLieup(lieup);
        }

}}
public void modifiertypead(int idliv,String typead){
    for(Adventure i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;
        }
       else if(i.getIdliv()==idliv){
            i.setTypead(typead);
        }

}

}
@Override
public void supprimerliv(int idliv){
    for(Adventure i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;
        }
       else if(i.getIdliv()==idliv){
            livre.remove(i);
}
    }

}
}





