package TP7;
public class TestExceptions {
    public static double effectuerPaiement(double montant, double solde) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Montant invalide !");
        }
        if (montant > solde) {
            throw new ArithmeticException("Solde insuffisant !");
        }
        return solde - montant;
    }

    public static double lireMontant(String valeur) {
        try {
            double montant = Double.parseDouble(valeur);

            if (montant < 0) {
                throw new IllegalArgumentException("Montant négatif !");
            }
            return montant;
        } catch (NumberFormatException e) {
            System.out.println("Erreur: valeur non numérique");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); }
        return 0; }
    public static double lireMontant2(String valeur) throws Exception {
        double montant = Double.parseDouble(valeur);
        if (montant < 0) {
            throw new Exception("Montant négatif !");
        }
        return montant;
    }
    public static double lireTransaction(double[] tab, int index) {
        return tab[index];
    }
    public static void main(String[] args) {
        try {
            double solde = effectuerPaiement(150, 100);
            System.out.println("Nouveau solde: " + solde);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur: montant invalide");
        } catch (ArithmeticException e) {
            System.out.println("Erreur: solde insuffisant");
        } finally {
            System.out.println("Fin de la transaction");
        }
        double m = lireMontant("abc");
        System.out.println("Montant: " + m);
        try {
            double m2 = lireMontant2("-5");
            System.out.println(m2);

        } catch (Exception e) {
            System.out.println("Erreur capturée: " + e.getMessage());
        }
        try {
            double[] tab = {10, 20};
            System.out.println(lireTransaction(tab, 5));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erreur: index invalide");
        } catch (NullPointerException e) {
            System.out.println("Erreur: tableau null");
        }
    }
}