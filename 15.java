import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Parolni kiriting: ");
        String parol = input.nextLine();

        boolean kattaHarf = false;
        boolean kichikHarf = false;
        boolean raqam = false;
        boolean maxsusBelgi = false;

        for (int i = 0; i < parol.length(); i++) {
            char belgi = parol.charAt(i);

            if (Character.isUpperCase(belgi)) {
                kattaHarf = true;
            } else if (Character.isLowerCase(belgi)) {
                kichikHarf = true;
            } else if (Character.isDigit(belgi)) {
                raqam = true;
            } else {
                maxsusBelgi = true;
            }
        }

        int ball = 0;

        if (parol.length() >= 8) {
            ball++;
        }

        if (kattaHarf) {
            ball++;
        }

        if (kichikHarf) {
            ball++;
        }

        if (raqam) {
            ball++;
        }

        if (maxsusBelgi) {
            ball++;
        }

        System.out.println("\n--- PAROL TEKSHIRUVI ---");
        System.out.println("Parol uzunligi: " + parol.length());
        System.out.println("Katta harf: " + (kattaHarf ? "Bor" : "Yo'q"));
        System.out.println("Kichik harf: " + (kichikHarf ? "Bor" : "Yo'q"));
        System.out.println("Raqam: " + (raqam ? "Bor" : "Yo'q"));
        System.out.println("Maxsus belgi: " + (maxsusBelgi ? "Bor" : "Yo'q"));

        if (ball <= 2) {
            System.out.println("Parol kuchliligi: ZAIF");
        } else if (ball <= 4) {
            System.out.println("Parol kuchliligi: O'RTACHA");
        } else {
            System.out.println("Parol kuchliligi: KUCHLI");
        }

        if (ball <= 2) {
            System.out.println("\nTavsiyalar:");
            if (parol.length() < 8) {
                System.out.println("- Parolni kamida 8 ta belgidan iborat qiling.");
            }
            if (!kattaHarf) {
                System.out.println("- Katta harf qo'shing.");
            }
            if (!kichikHarf) {
                System.out.println("- Kichik harf qo'shing.");
            }
            if (!raqam) {
                System.out.println("- Raqam qo'shing.");
            }
            if (!maxsusBelgi) {
                System.out.println("- Maxsus belgi qo'shing (!, @, #, $).");
            }
        }

        input.close();
    }
}