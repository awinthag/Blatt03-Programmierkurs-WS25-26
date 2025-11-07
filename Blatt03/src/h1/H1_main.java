package h1;

public class H1_main {

    public static void main(String[] args) {
        double guthaben = 0;
        double monEingang = 0;
        int rating = 0;
        boolean warnhinweis = false;
        boolean negativ = false;

        if (guthaben < 0) {
            negativ = true;
            if (monEingang >= (-1*guthaben)) {
                rating = rating+1;
            } else if (monEingang < (-1*guthaben)) {
                rating = rating -1;
                warnhinweis = true;
            }
        } else if (guthaben > 0) {
            rating = rating + 3;
        } else if (guthaben == 0) {
            rating = rating +2;
        }

    }

}
