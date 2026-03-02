package hospital.pathology;
//Declaration de l'interface "PathologyChecker"
public interface PathologyChecker {
    //Methode abstraite qui vérifie si un patient a une pathologie
    boolean hasPathology(int healthIndex);
    // Methode abstraite qui retourne l'unité medicale concernée par la pathologie
    String getUnit();
}
