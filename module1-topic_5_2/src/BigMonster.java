import java.util.Random;
import java.util.Scanner;

public class BigMonster extends Monster {
    BigMonster(int sizeBoard) {
        super(sizeBoard);
        setImage("\uD83D\uDC79");
    }

    @Override
    public boolean taskMonster(int difficultGame) {
        int answer;
        int Firstnumber;
        int Secondnumber;
        int Thirdnumber;
        int trueAnswer;
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        switch(difficultGame){
            case 1:
                return taskMonster();
            case 2:
                System.out.println("Решите задачу:");


                Firstnumber = random.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
                Secondnumber = random.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
                Thirdnumber = random.nextInt(100 * (difficultGame - 1), 100 * difficultGame);

                trueAnswer = Firstnumber * Secondnumber - Thirdnumber ;

                System.out.println("Реши пример: " + Firstnumber + " * " + Secondnumber + " - " + Thirdnumber + " = ?");


                answer = scanner.nextInt();

                if (trueAnswer == answer) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                } else {
                    System.out.println("Ты проиграл эту битву!");
                    return false;
                }
            case 3:
                System.out.println("Решите задачу:");


                Firstnumber = random.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
                Secondnumber = random.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
                Thirdnumber = random.nextInt(100 * (difficultGame - 1), 100 * difficultGame);



                trueAnswer = Firstnumber * Secondnumber - Thirdnumber ;

                System.out.println("Реши пример: " + Firstnumber + " * " + Secondnumber + " - " + Thirdnumber + " = ?");


                answer = scanner.nextInt();

                if (trueAnswer == answer) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                } else {
                    System.out.println("Ты проиграл эту битву!");
                    return false;
                }
            case 4:
                System.out.println("Решите задачу:");


                Firstnumber = random.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
                Secondnumber = random.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
                Thirdnumber = random.nextInt(100 * (difficultGame - 1), 100 * difficultGame);

                trueAnswer = Firstnumber * Secondnumber - Thirdnumber ;

                System.out.println("Реши пример: " + Firstnumber + " * " + Secondnumber + " - " + Thirdnumber + " = ?");


                answer = scanner.nextInt();

                if (trueAnswer == answer) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                } else {
                    System.out.println("Ты проиграл эту битву!");
                    return false;
                }
            case 5:
                System.out.println("Решите задачу:");


                Firstnumber = random.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
                Secondnumber = random.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
                Thirdnumber = random.nextInt(100 * (difficultGame - 1), 100 * difficultGame);

                trueAnswer = Firstnumber * Secondnumber - Thirdnumber ;

                System.out.println("Реши пример: " + Firstnumber + " * " + Secondnumber + " - " + Thirdnumber + " = ?");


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

    public boolean taskMonster() {
        return super.taskMonster(1);
    }
}
