package h3;

public class H3_main {

    public static void main(String[] args) {
        int max = 5; //maximale Plätze
        int fix = 2; //bereits belegte Plätze
        int wartend = 2; //zu vergebene Plätze 
        boolean istVoll = false;

        while (fix < max && wartend > 0) {
            fix++;
            wartend--;
        }

        if (fix == max) {
            istVoll = true;
        } else istVoll = false;

    }

}
