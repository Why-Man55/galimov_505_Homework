public class Tea {
    public static void main(String[] arg){
        makeTea(3, 0.7, 12, 20);
    }

    public static void makeTea (int cups, double water, int tea, int temp) {
        for (int i = 1; i <= cups; i++){
            System.out.println("Checking ingredients for cup №" + i);
            water = checkWater(water);
            tea = checkTea(tea);

            System.out.println("boil for cup №" + i);
            temp = boilWater(temp);

            System.out.println("making...");
            System.out.println("cup №" + i + " is done!");
            System.out.println();

            water -= 0.5f;
            tea -= 5;
        }

        System.out.printf("water left: %.1f", water);
        System.out.println();
        System.out.println("tea left: " + tea);
    }

    public static double checkWater(double water){
        return water >= 0.5 ? water : water + 1.2;
    }

    public static int checkTea(int tea){
        return tea >= 5 ? tea : tea + 50;
    }

    public static int boilWater(int temp){
        while (temp < 100){
            temp += 1;
        }
        return temp;
    }
}