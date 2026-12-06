import java.util.Random;
import java.util.Scanner;

public class Monster {
    private String image = "\uD83E\uDDDF";
    private final int x, y;

    Monster(int sizeBoard) {
        Random random = new Random();
        x = 1 + random.nextInt(sizeBoard);
        y = 1 + random.nextInt(sizeBoard - 1);
    }
    int a;
    int b;

    int answer;
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public boolean conflictPerson(int personX, int personY) {
        return personX == x && personY == y;
    }

    public boolean taskMonster(int difficultGame) {


        int trueAnswer = a+b;

        System.out.println("Решите задачу:");

        switch(difficultGame){
            case 1:
                a = random.nextInt(10);
                b = random.nextInt(10);

                trueAnswer=a+b;
                System.out.println("Реши пример: " + a + " + " + b + " = ?");

                answer = scanner.nextInt();

                if (trueAnswer == answer) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                } else {
                    System.out.println("Ты проиграл эту битву!");
                    return false;
                }
            case 2:
                a = random.nextInt(100);
                b = random.nextInt(100);
                trueAnswer=a+b;

                System.out.println("Реши пример: " + a + " + " + b + " = ?");

                answer = scanner.nextInt();

                if (trueAnswer == answer) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                } else {
                    System.out.println("Ты проиграл эту битву!");
                    return false;
                }
            case 3:
                a = random.nextInt(500);
                b = random.nextInt(500);
                trueAnswer=a+b;

                System.out.println("Реши пример: " + a + " + " + b + " = ?");

                answer = scanner.nextInt();

                if (trueAnswer == answer) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                } else {
                    System.out.println("Ты проиграл эту битву!");
                    return false;
                }
            case 4:
                a = random.nextInt(1000);
                b = random.nextInt(1000);
                trueAnswer=a+b;

                System.out.println("Реши пример: " + a + " + " + b + " = ?");

                answer = scanner.nextInt();

                if (trueAnswer == answer) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                } else {
                    System.out.println("Ты проиграл эту битву!");
                    return false;
                }
            case 5:
                a = random.nextInt(1500);
                b = random.nextInt(1500);
                trueAnswer=a+b;

                System.out.println("Реши пример: " + a + " + " + b + " = ?");

                answer = scanner.nextInt();

                if (trueAnswer == answer) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                } else {
                    System.out.println("Ты проиграл эту битву!");
                    return false;
                }
            default:
                return false;
        }
    }
}
