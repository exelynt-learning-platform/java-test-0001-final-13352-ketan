class HollowDiamondPattern {

    static void printHollowDiamond(int n) {

        for (int i = 1; i <= 2 * n - 1; i++) {

            int row = (i <= n) ? i : 2 * n - i;

            for (int j = 1; j <= n - row; j++)
                System.out.print(" ");

            System.out.print("*");

            if (row > 1) {
                for (int j = 1; j <= 2 * row - 3; j++)
                    System.out.print(" ");
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 5;
        printHollowDiamond(n);
    }
}
