public class Adherant {
    int idadh;
    String nom;
    String mail;
    String tel;
    int age;
public Adherant(int idadh,String nom,String mail,String tel,int age){
    this.idadh=idadh;
    this.nom=nom;
    this.mail=mail;
    this.tel=tel;
    this.age=age;

}
public int getIdadh() {
    return idadh;
}
public void setIdadh(int idadh) {
    this.idadh = idadh;
}
public String getNom() {
    return nom;
}
public void setNom(String nom) {
    this.nom = nom;
}
public String getMail() {
    return mail;
}
public void setMail(String mail) {
    this.mail = mail;
}
public String getTel() {
    return tel;
}
public void setTel(String tel) {
    this.tel = tel;
}
public int getAge() {
    return age;
}
public void setAge(int age) {
    this.age = age;
}

@Override
public String toString(){
    return "idadh:"+idadh+"nom:"+nom+"mail:"+mail+"tel:"+tel;
}

}
