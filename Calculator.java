import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Введите ваше имя");
        String userName = scan.nextLine();
	System.out.println();

        System.out.println("Выберите номер операции:\n1)Сумма\n2)Вычитание\n3)Умножение\n4)Деление");
	System.out.println();
        int operation = scan.nextInt();
	System.out.println();

        System.out.println("Введите первое число");
        double firstNum = scan.nextDouble();
	System.out.println();

        System.out.println("Введите второе число");
        double secondNum = scan.nextDouble();
	System.out.println();

        switch (operation) {

            case 1:
                System.out.println(userName + ", Ваш результат: " + (firstNum + secondNum));
                break;

            case 2:
                System.out.println(userName + ", Ваш результат: " + (firstNum - secondNum));
                break;

            case 3:
                System.out.println(userName + ", Ваш результат: " + (firstNum * secondNum));
                break;

            case 4:
                System.out.println(secondNum == 0 ? "Делить на 0 невозможно" : userName + ", Ваш результат: " + (firstNum / secondNum));
                break;
            default:
                System.out.println("Произошла ошибка: Проверьте правильность номера оператора");
        }
        scan.close();
    }
}