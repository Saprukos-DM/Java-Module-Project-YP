import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Race race = new Race();
        for( int i = 1; i <= 3; i++) {

            String brand = "";
            while (true) {
                System.out.println("Введите название машины №" + i + ":");
                brand = scanner.nextLine().trim();
                if (!brand.isEmpty()) {
                    break;
                }
                System.out.println("Название не может быть пустым");
            }

            int speed = 0;
            while (true) {
                System.out.println("Введите скорость машины №" + i + ":");
                if (!scanner.hasNextInt()) {
                    System.out.println("Неправильная скорость");
                    scanner.nextLine();
                    continue;
                }
                speed = scanner.nextInt();
                scanner.nextLine();
                if (speed > 0 && speed <= 250) {
                    break;
                }
                System.out.println("Неправильная скорость");
            }


            Car car = new Car(brand, speed);
            race.checkLeader(car);
        }

        System.out.println("Самая быстрая машина: " + race.leader);
        scanner.close();
    }
}