public class Chairs {
    public static void main(String[] args) {
        //{from, to}
        int[][] filled = {
                {1,7},
                {11,13},
                {15,17},
                {22,24},
                {26, 30}
        };
        int lastCount = 0;

        //Обработка 1 места
        if (filled[0][0] - 1 >= 4) {
            lastCount = 4;
        }
        //обоаботка занятых мест
        for (int i = 0; i < filled.length - 1; i++){
            if (filled[i + 1][0] - filled[i][1] - 1 >= 4) {
                if (lastCount == 0){
                    lastCount = filled[i][1] + 4;
                } else {
                    break;
                }
            }
        }
        //обработка 30 места
        if ((30 - filled[filled.length - 1][1] >= 4) && (lastCount == 0))  {
            lastCount = 30;
        }
        //блок вывода
        if (lastCount >= 4){
            System.out.println("Номера посадочных мест с " + lastCount + " по " + (lastCount - 3));
        } else {
            System.out.println("Ничего не подходит");
        }
    }
}