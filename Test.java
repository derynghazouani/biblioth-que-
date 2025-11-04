import java.time.LocalDate;
import java.util.ArrayList;

public class Test {
   
    public static void main(String[] args) {
        
       
        ArrayList<Romance> romance = new ArrayList<>();
        ArrayList<Fantasy> fantasy = new ArrayList<>();
        ArrayList<Adventure> adventure = new ArrayList<>();
        
        Bibromance bibRomance = new Bibromance(romance);
        Bibfantasy bibFantasy = new Bibfantasy(fantasy);
        Bibadventure bibAdventure = new Bibadventure(adventure);


        bibRomance.ajouterliv(1, "Romance Book 1", "Author 1", "Historical");
        bibRomance.ajouterliv(2, "Romance Book 2", "Author 2", "Historical");
        bibRomance.ajouterliv(3, "Romance Book 3", "Author 3", "Historical");
        bibFantasy.ajouterliv(1, "Fantasy Book 1", "Author 4", "Magic Type 1");
        bibFantasy.ajouterliv(2, "Fantasy Book 2", "Author 5", "Magic Type 1");
        bibFantasy.ajouterliv(3, "Fantasy Book 3", "Author 6", "Magic Type 1");
        bibAdventure.ajouterliv(1, "Adventure Book 1", "Author 7", "Location 1", "Type A");
        bibAdventure.ajouterliv(3, "Adventure Book 2", "Author 8", "Location 1", "Type A");
        bibAdventure.ajouterliv(3, "Adventure Book 3", "Author 9", "Location 1", "Type A");


        System.out.println("Livres de Romance:");
        for (Romance rmc : bibRomance.getLivre()) {
            System.out.println(rmc);
        }
        
        System.out.println("\nLivres de Fantasy:");
        for (Fantasy fntc : bibFantasy.getLivre()) {
            System.out.println(fntc);
        }
        System.out.println("\nLivres d'Aventure:");
      
        for (Adventure advnt : bibAdventure.getLivre()) {
            System.out.println(advnt);
        }
      
        Listadh listAdherants = new Listadh();
        listAdherants.ajouteradh(101, "Adherant 1", "email1@example.com", "1234567890", 25);
        listAdherants.ajouteradh(102, "Adherant 2", "email2@example.com", "0987654321", 30);
        
  
        System.out.println("\nAdhérents:");
        for (Adherant adh : listAdherants.getListadh()) {
            System.out.println(adh);
        }
        
   
        Gestionemprunt gestionEmprunt = new Gestionemprunt();
        Emprunt emprunt = new Emprunt(1, 1, 101, LocalDate.now(), LocalDate.now().plusDays(7), false);
        gestionEmprunt.ajouteremprunt(1, 1, 101, LocalDate.now(), LocalDate.now().plusDays(7), false);
        
     
        System.out.println("\nEmprunts:");
        for (Emprunt e : gestionEmprunt.getEmprunt()) {
            System.out.println(e);
        }
        
       
        emprunt.prolong(5);
        System.out.println("\nEmprunt après prolongation:");
        System.out.println(emprunt);

        bibRomance.modifiertit(1, "New Romance Book Title");
        bibFantasy.modifiertypemagie(2, "New Magic Type");
        

        System.out.println("\nLivres après modification:");
        for (Romance rmc : bibRomance.getLivre()) {
            System.out.println(rmc);
        }
        for (Fantasy fntc : bibFantasy.getLivre()) {
            System.out.println(fntc);
        }
       


     System.out.println("Suppression d'un livre de Romance:");
     bibRomance.supprimerliv(1); 
     for (Romance rmc : bibRomance.getLivre()) {
        System.out.println(rmc);
    }


     System.out.println("\nSuppression d'un livre de Fantasy:");
     bibFantasy.supprimerliv(2);
     for (Fantasy fntc : bibFantasy.getLivre()) {
        System.out.println(fntc);
    }
   


     System.out.println("\nSuppression d'un adhérent:");
     listAdherants.supprimeradh(101);
     for (Adherant adh : listAdherants.getListadh()) {
         System.out.println(adh);
     }
 }}

    
