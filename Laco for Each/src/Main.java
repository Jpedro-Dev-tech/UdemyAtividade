public class Main {
    public static void main(String[] args) {
        String[] vect = new String[] {"Joao, Pedro, Theo"};

        for (int i = 0; i < vect.length; i++) {
            System.out.println(vect[i]);
        }
        System.out.println("--------------------------------------");
        for (String s : vect) {
            System.out.println(s);
        }
    }
}