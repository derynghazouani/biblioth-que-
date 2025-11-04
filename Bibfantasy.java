import java.util.ArrayList;
public class Bibfantasy implements BIB{
    public ArrayList<Fantasy> livre;


public Bibfantasy(ArrayList<Fantasy> livre){
    this.livre=livre;
}


public ArrayList<Fantasy> getLivre() {
    return livre;
}


public void setLivre(ArrayList<Fantasy> livre) {
    this.livre = livre;
}
public void ajouterliv(int idliv,String tit,String aut,String typemagie){
   for (Fantasy  i : livre) {
    if(i.getIdliv()==idliv){
        System.out.println("erreur livre existe deja");
        break;
    }
    else{ 
    Fantasy liv= new Fantasy(idliv, tit, aut,typemagie);
    livre.add(liv);}
       
   }}
   @Override
public void afficher(){
 for(Fantasy i:livre){
                 System.out.println(i);

 }
}
@Override
public Boolean trouverliv(int idliv){
    for(Fantasy i:livre){
        if(i.getIdliv()==idliv){
            return true;
        }
       
    }

    return false;
}
@Override
public void modifiertit(int idliv,String tit){
    for(Fantasy i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;
        }
       else if(i.getIdliv()==idliv){
            i.setTit(tit);
            break;
        }}
        

}

@Override
public void modifieraut(int idliv,String aut){
    for(Fantasy i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;
        }
       else if(i.getIdliv()==idliv){
            i.setAut(aut);
            break;
        }}}

public void modifiertypemagie(int idliv,String typemagie){
    for(Fantasy i:livre){
    if(trouverliv(idliv)==false){
        System.out.println("livre nexiste pas");
        break;
    }
   else if(i.getIdliv()==idliv){
        i.setTypemagie(typemagie);
        break;
    }}}
@Override
public void supprimerliv(int idliv){
    for(Fantasy i:livre){
        if(trouverliv(idliv)==false){
            System.out.println("livre nexiste pas");
            break;}
       else if(i.getIdliv()==idliv){
            livre.remove(i);
}
    }

}
}



