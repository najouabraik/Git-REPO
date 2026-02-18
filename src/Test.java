import java.util.Scanner;

public class Test {

    // Méthode pour afficher un message de bienvenue
    public static void afficherBienvenue(String nom) {
        System.out.println("Bienvenue ");
        
        System.out.println("Bienvenue " + nom + " dans le programme !");
        System.out.println("Bienvenue " + nom + " dans le programme !");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Programme de Test =====");

        // Demander le nom de l'utilisateur
        System.out.print("Entrez votre nom : ");
        String nom = scanner.nextLine();

        // Appel de la méthode
        afficherBienvenue(nom);

        // Condition
        if (nom.equalsIgnoreCase("Yosr")) {
            System.out.println("Nom reconnu 😄");
        } else {
            System.out.println("Bonjour nouvel utilisateur !");
        }

        // Boucle
        System.out.println("\nAffichage des nombres de 1 à 5 :");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Nombre : " + i);
        }

        System.out.println("\nFin du programme. Merci !");
        scanner.close();
    }
}
