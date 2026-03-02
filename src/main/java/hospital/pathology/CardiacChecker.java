package hospital.pathology;

public class CardiacChecker implements PathologyChecker {
 // implémentation de la methode "hasPathology"
    @Override
    public boolean hasPathology(int healthIndex) {
        return healthIndex % 3 == 0;// Vérifie si le patient a un problème cardiaque (index divisible par 3)
    }
 // implémentation de la methode "getUnit()"
    @Override
    public String getUnit() {
        return "Cardiologie";
    }
}
