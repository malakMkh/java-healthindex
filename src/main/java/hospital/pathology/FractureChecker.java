package hospital.pathology;

public class FractureChecker implements PathologyChecker {
 // implémentation de la méthode "hasPathology"
    @Override
    public boolean hasPathology(int healthIndex) {
        return healthIndex % 5 == 0;// Vérifie si le patient a une fracture (index divisible par 5)
    }
 // implémentation de la methode "getUnit()""
    @Override
    public String getUnit() {
        return "Traumatologie";
    }   
}
