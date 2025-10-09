public class Cinema2 {
        public static void main (String args[]) {
                int step2D = 27;
		int step3D = 35;
		int vikaBonus = 200;
		boolean flag2D = true;
		boolean flag3D = true;
		boolean vanya, andr, katya;
		int[] prices = {27, 35};

                while (flag2D && flag3D) {
                        for (int film = 0; film < 2; film++) {
                                int price = prices[film];
                                vanya = price <= 500;
                                andr = price <= 200 + vikaBonus;
                                katya = price > 300;
                                if (vanya && andr && katya) {
                                        if (film == 0) {
                                                System.out.println("Выбрали 2D фильм: без скидки - " + prices[film] + ", со скидкой - " + (int) (prices[film] * 0.85));
						flag2D = false;
                                        } else {
                                                System.out.println("Выбрали 3D фильм: без скидки - " + prices[film] + ", со скидкой - " + (int) (prices[film] * 0.85));
						flag2D = false;
                                        }
                                }
                        }

                        if (prices[0] + step2D <= 500) {
                                prices[0] = prices[0] + step2D;
                        } else { 
                                flag2D = false;
                        }

                        if (prices[1] + 35 <= 500) {
                                prices[1] = prices[1] + 35;
                        } else {
                                flag3D = false;
                        }

                }
        }
}