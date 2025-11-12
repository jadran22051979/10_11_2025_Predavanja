public class Main {
    public static void main(String[] args) {
        ispisPozdrava();
        ispis("Marko");
        ispis(33);
        System.out.println(zbroji(3, 87));
        String s = "ana ";
        boolean res = isPalindrome(s);

        if (res) {
            System.out.println('"' + s + '"' + " is a palindrome.");
        } else {
            System.out.println('"' + s + '"' + " is not a palindrome.");
        }

    }

    //Vanjska metoda izvan glavne metode
    private static void ispisPozdrava() {
        System.out.println("Pozdrav bezveze za primjer!");
    }

    private static void ispis(String string) {
        System.out.println("Pozdrav :" + string);
    }

    //Drugačiji tip podatka(parametra) i ovdje je int
    private static void ispis(int broj) {
        System.out.println("Pozdrav :" + broj);
    }

    private static int zbroji(int x, int y) {
        int w = x + y;
        return w;
    }

    private static boolean isPalindrome(String string) {


        //Pretvaramo ga u mala slova da ne bude razlike case sensitive
        string = string.toLowerCase().trim();

        // Obrnuti string
        String obrnuti = "";
        for (int i = string.length() - 1; i >= 0; i--) {
            obrnuti = obrnuti + string.charAt(i);
        }

        //Usporedba originalnog i obrnutog stringa
        return string.equals(obrnuti);


    }


}
