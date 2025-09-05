import java.util.*;


public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        User user = new User();
        user.run();
    }
}
    class User {
        private double height;
        private double weight;
        private Scanner input = new Scanner(System.in);
        private ImtLogic log = new ImtLogic();
        public void run() {
            System.out.println("Добро пожаловать в консольный ИМТ!");

            while(true) {
                System.out.println("Введите свой рост (Пример '1.75' или 0 - для выхода): ");
                height = input.nextDouble();
                if (height == 0) {
                    System.out.println("Выход из приложение.");
                    break;
                }
                System.out.println("Введите свой вес в кг (Пример '65'): ");
                weight = input.nextDouble();
                double bmi = log.ImtLogic(height, weight);
                System.out.printf("Ваш ИМТ: %.2f\n", bmi);

                double minWeight = 18.5 * (height * height);
                double maxWeight = 24.9 * (height * height);
                if (bmi < 18.5) {
                    System.out.println("Недостаток веса.");
                    System.out.printf("Вам нужно набрать минимум: %.1f кг\n", (minWeight - weight));
                } else if (bmi < 25) {
                    System.out.println("Норма.");
                    System.out.printf("Ваш нормальный диапазон веса: %.1f - %.1f кг\n", minWeight, maxWeight);
                } else if (bmi < 30) {
                    System.out.println("Избыточный вес.");
                    System.out.printf("Вам нужно сбросить минимум: %.1f кг\n", (weight - maxWeight));
                } else if (bmi < 35) {
                    System.out.println("Ожирение 1 степени.");
                    System.out.printf("Вам нужно сбросить минимум: %.1f кг\n", (weight - maxWeight));
                } else if (bmi < 40) {
                    System.out.println("Ожирение 2 степени.");
                    System.out.printf("Вам нужно сбросить минимум: %.1f кг\n", (weight - maxWeight));
                } else {
                    System.out.println("Ожирение 3 степени.");
                    System.out.printf("Вам нужно сбросить минимум: %.1f кг\n", (weight - maxWeight));
                }
            }
        }
    }

    class ImtLogic {
        public double ImtLogic(double heigth, double weight) {
            return weight / (heigth * heigth);
        }
    }
