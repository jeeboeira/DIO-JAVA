package application;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class applicationProcess {

    static ArrayList <String> selectedCandidatesArray = new ArrayList<>();
    static double baseSalary = 2000.0;

    public static void main(String[] args) {
        System.out.println("Hiring process");
        analyzeCandidate(baseSalary, 1000);
        analyzeCandidate(baseSalary, 2000);
        analyzeCandidate(baseSalary, 3000);
        selectCandidates(baseSalary);
        printSelectedCandidates();
        for(String candidate : selectedCandidatesArray) {
            contactCandidate(candidate);
        }
    }

    static void contactCandidate(String candidate) {
        int attemptsMade = 1;
        boolean keepTrying = true;
        boolean answered = false;

        do {
            answered = answerCall();
            keepTrying = !answered;
            if (keepTrying){
                attemptsMade++;
            } else {
                System.out.println("Contact successfully made!");
            }
        } while(keepTrying && attemptsMade < 3);

        if (answered) {
            System.out.printf("We reached %s on the %d attempt.%n", candidate, attemptsMade);
        } else {
            System.out.printf(
                "Could not reach candidate %s. Maximum number of %d attempts was made.%n", 
                candidate, 
                attemptsMade
            );
        }
    }

    // Helper method
    static boolean answerCall() {
        return new Random().nextInt(3)==1;
    }

    static void printSelectedCandidates() {
        System.out.println("Selected Candidates:");

        // Option 1
        // for (int i=0; i < selectedCandidatesArray.size(); i++ ){
            // System.out.printf("Candidate nº %d - %s%n", i+1, selectedCandidatesArray.get(i));
        // }

        // Option 2
        int number = 1;
        for (String candidate : selectedCandidatesArray) {
            System.out.printf("Candidate nº %d - %s%n", number, candidate);
            number++;
        }
    }

    static void selectCandidates (double baseSalary) {
        String [] candidates = {
            "ALICE",
            "BRUNO",
            "CARLA",
            "DANIEL",
            "EDUARDA",
            "FELIPE",
            "GABRIELA",
            "HENRIQUE",
            "ISABELA",
            "JOAO",
            "KAREN",
            "LUCAS",
            "MARIANA",
            "NATALIA",
            "OTAVIO",
            "PATRICIA",
            "RAFAEL",
            "SABRINA",
            "THIAGO",
            "VITORIA"
        };

        int selectedCount = 0;
        int currentIndex = 0;
        

        while(selectedCount < 5 && currentIndex < candidates.length) {
            String candidate = candidates[currentIndex];
            double desiredSalary = desiredSalary();

            System.out.printf(
                "Candidate %s requested a salary of %.2f.%n", 
                candidate, 
                desiredSalary
            );

            if(baseSalary >= desiredSalary) {
                System.out.printf("Candidate %s was selected for the position.%n", candidate);
                selectedCount++;
                selectedCandidatesArray.add(candidate);
            }
            currentIndex++;
        }
    }

    static double desiredSalary() {
        return ThreadLocalRandom.current().nextDouble(1800, 2200);
    }

    static void analyzeCandidate(double baseSalary, double desiredSalary) {
        if (baseSalary > desiredSalary) {
            System.out.println("CALL THE CANDIDATE");
        } else if (baseSalary == desiredSalary) {
            System.out.println("CALL THE CANDIDATE WITH A COUNTER OFFER");
        } else {
            System.out.println("WAITING FOR THE RESULTS OF OTHER CANDIDATES");
        }
    }
}