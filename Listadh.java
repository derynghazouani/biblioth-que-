import java.util.ArrayList;
public class Listadh {
    public ArrayList<Adherant> listadh;


    public Listadh(){
        this.listadh=new ArrayList<>();
    }


    public ArrayList<Adherant> getListadh() {
        return listadh;
    }


    public void setListadh(ArrayList<Adherant> listadh) {
        this.listadh = listadh;
    }
public void ajouteradh(int idadh,String nom,String mail,String tel,int age){
    for(Adherant i:listadh){
        if(i.getIdadh()==idadh){
            System.out.println("erreur adherant existe deja");

        }

    }
    Adherant adh=new Adherant(idadh,nom,mail,tel,age);
    listadh.add(adh);
}
public Boolean trouveradh(int idadh){
    for(Adherant i:listadh){
        if(i.getIdadh()==idadh){
            return true;

        }

    }
    return false;
}
public void supprimeradh(int idadh){
   for(Adherant i:listadh){
        if(i.getIdadh()==idadh){
          listadh.remove(i);

    }

}
} 
public void modifiernom(int idadh,String nom){
    for(Adherant i:listadh){
        if(i.getIdadh()==idadh){
            i.setNom(nom);
}

}

}
public void modifierage(int idadh,int age){
    for(Adherant i:listadh){
        if(i.getIdadh()==idadh){
            i.setAge(age);
}

}

}
public void modifiertel(int idadh,String tel){
    for(Adherant i:listadh){
        if(i.getIdadh()==idadh){
            i.setTel(tel);
}

}

}
public void modifiermail(int idadh,String mail){
    for(Adherant i:listadh){
        if(i.getIdadh()==idadh){
            i.setMail(mail);
}

}

}

}


