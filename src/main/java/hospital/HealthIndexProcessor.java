package hospital;

import hospital.pathology.PathologyChecker;
import hospital.pathology.CardiacChecker;
import hospital.pathology.FractureChecker;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class HealthIndexProcessor {

    private final List<PathologyChecker> checkers;
// Initialise la liste des checkers et  ajout des pathologies connues
    public HealthIndexProcessor() {
        checkers = new ArrayList<>();
        checkers.add(new CardiacChecker());
        checkers.add(new FractureChecker());
    }
// Méthode qui traite l'index de santé du patient
    public String process(int healthIndex) {
        List<String> units = checkers.stream()
                .filter(checker -> checker.hasPathology(healthIndex))
                .map(PathologyChecker::getUnit)
                .collect(Collectors.toList());

        return String.join(", ", units);
    }
}
