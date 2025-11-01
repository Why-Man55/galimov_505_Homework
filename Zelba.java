import java.util.Scanner;
public class Zelba {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Введи \"Start\"");
            String startMessage = sc.next();
            if (startMessage.trim().equalsIgnoreCase("start")){
                break;
            }
        }

        helloScreen();

        int mageLevel = 0;
        double weight = 10.5;
        String[] inventory = {"Старый меч", "Кожанка от папы", "Обед от мамы", "Какой-то мусор", "Пустой карман"};
        boolean flag = false;
        boolean isMessageFound = false;

        while (true){
            if (flag) {
                break;
            }
            System.out.println("Что будем делать дальше?");
            System.out.println();
            System.out.println("1. Магазин");
            System.out.println("2. Инвентарь");
            System.out.println("3. Приключение");
            System.out.println("4. Башня мага");
            System.out.println("0. Выйти");
            System.out.println();
            int choose = sc.nextInt();

            switch (choose) {
                case 1:
                    shop();
                    break;
                case 2:
                    showInventory(inventory, weight);
                    break;
                case 3:
                    double lastWeight = weight;
                    weight = adventure(sc, weight, isMessageFound);
                    if (weight - lastWeight > 10){
                        inventory[4] = "Тухлое яйцо и записка: \"три буквы,три цифры!\"";
                        isMessageFound = true;
                    }
                    break;
                case 4:
                    mageLevel = mageTower(sc, mageLevel);
                    break;
                default:
                    System.out.println("Уверен?");
                    System.out.println("1. Да       2. Нет");
                    System.out.println();
                    int answer1 = sc.nextInt();
                    if (answer1 == 1) {
                        System.out.println("Точно уверен?");
                        System.out.println("1. Да       2. Нет");
                        System.out.println();
                        int answer2 = sc.nextInt();
                        if (answer2 == 1) {
                            flag = true;
                            break;
                        }
                    }
            }
        }
    }

    public static void helloScreen(){
        System.out.println("ДОБРО ПОЖАЛОВАТЬ В ZELBA!");
        //Потом нарисую через циклы
        System.out.println("        #       ");
        System.out.println("       ###      ");
        System.out.println("      #####     ");
        System.out.println("     #######    ");
        System.out.println("    #       #   ");
        System.out.println("   ###     ###  ");
        System.out.println("  #####   ##### ");
        System.out.println(" ####### #######");
        System.out.println();
        System.out.println("AAA-игра с фотореалистичной графикой в жанре\nvisual interactive realistic universal satisfaction (V.I.R.U.S)");
        System.out.println();
    }

    public static void shop() {
        System.out.println();
        System.out.println("Магазин еще не простроен.\nУзбеки не знают ООП");
        System.out.println();
    }

    public static void showInventory(String[] inv, double w){
        System.out.println();
        for (int i = 0; i <= 4; i++){
            System.out.println(inv[i]);
        }
        System.out.println("Общий вес: " + w);
        System.out.println();
    }

    public static double adventure(Scanner sc, double w, boolean isMessageFound) {
        double subWeight = w;
        for (int i = 1; i <= 5; i++) {
            subWeight += ((i % 3) + i) * 0.1;
            System.out.println("Волна " + i);
            System.out.println();
            System.out.println("Со зверей из леса выпало " + ((i % 3) + i) + " ед лута. Он добавлен в \"Какой-то мусор\"");
            System.out.println();
            System.out.println("Продолжить?");
            System.out.println("1. Да       2. Нет");
            System.out.println();
            int answer = sc.nextInt();
            if (answer == 2) {
                return subWeight;
            }
        }
        if (!isMessageFound){
            System.out.println("Ого, с волка выпал странный предмет, напоминающий протухшее яйцо.\nВнутри записка кривым почерком: \"три буквы,три цифры!\"");
            System.out.println();
            return subWeight + 10;
        }
        return subWeight;
    }

    public static int mageTower(Scanner sc, int lvl){
        int subLvl = lvl;
        if (lvl == 0){
            System.out.println("Маг: ДЛЯ ВХОДА НУЖЕН ПАРОЛЬ! Но я его и сам не знаю, ведь потерял записку с подсказкой...");
            String onceTry = sc.next();
            sc.nextLine();
            if (onceTry.matches("[a-z,A-Z]{3},[0-9]{3}!")){
                System.out.println("Маг: О ТЫ УГАДАЛ! ПРОХОДИ!");
                subLvl = 1;
            } else {
                System.out.println("Маг: НЕЕ ВЕРНООООО!");
                return subLvl;
            }
        }
        switch (subLvl){
            case 1:
                subLvl += firstPuzzle(sc);
                break;
            default:
                System.out.println("Маг изучает ООП, ему не до вас");
                break;
        }
        return subLvl;
    }

    public static int firstPuzzle(Scanner sc){
        System.out.println("Но похоже, после пароля маг слишком устал и так что пошел заниматься своими делами.");
        return 0;
    }
}
