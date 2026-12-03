class modify {
    public static void main(String[] args) {
        int[] score = {-2, 0, 1, 50, 100, 120};
        int[] sort = reslut(score);

        System.out.print("[");
        for (int i = 0; i < sort.length; i++) {
            System.out.print(sort[i]);
            if (i < sort.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static int[] reslut(int[] score) {
        for (int i = 0; i < score.length; i++) {
            if (score[i] < 0) {
                score[i] = 0;
            }
            if (score[i] > 100) {
                score[i] = 100;
            }
        }

        for (int i = 0; i < score.length - 1; i++) {
            for (int j = i + 1; j < score.length; j++) {
                if (score[j] < score[i]) {
                    int temp = score[i];
                    score[i] = score[j];
                    score[j] = temp;
                }
            }
        }

        int size = score.length < 3 ? score.length : 3;
        int[] topThree = new int[size];
        for (int i = 0; i < size; i++) {
            topThree[i] = score[i];
        }
        return topThree;
    }
}