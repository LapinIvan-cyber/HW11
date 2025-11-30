//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
            int firstday = 3;
            for (int day = 1; day <= 31; day++) {
                if (day >= firstday && (day - firstday) % 7 == 0) {
                    System.out.println("Сегодня пятница " + day + "-e число.Необходимо подготовить отчет ");

                    int distanceCovered = 0;
                    int totalDistance = 42195;
                    do {
                        int remainingDistance = totalDistance - distanceCovered;
                        System.out.println("Держитесь! Осталось " + remainingDistance + " метров.");
                        distanceCovered += 500;
                    } while (distanceCovered <= totalDistance);
                    for (int o = 500; o <= totalDistance; o += 500) {
                        int remainingDistance = totalDistance - o;
                        System.out.println("Держитесь! Осталось " + remainingDistance + " метров.");

                    }
                    int budget = 1000;
                    int currentDay = 1;
                    int daysCount = 0;
                    while (budget > 0) {
                        if (currentDay % 5 == 0) {
                            System.out.println("День " + currentDay + " - парковка бесплатная.");
                        } else {
                            budget -= 100;
                            if (budget >= 0) {
                                daysCount++;
                                System.out.println("День " + currentDay + " - оплачено 100 ₽.");
                            }
                        }
                        currentDay++;
                    }
                    System.out.println("Количество дней парковки: " + daysCount);
                    budget = 1000;
                    daysCount = 0;

                    for (currentDay = 1; budget > 0; currentDay++) {
                        if (currentDay % 5 == 0) {
                            System.out.println("День " + currentDay + " - парковка бесплатная.");
                        } else {
                            budget -= 100;
                            if (budget >= 0) {
                                daysCount++;
                                System.out.println("День " + currentDay + " - оплачено 100 ₽.");
                            }
                        }
                    }
                    System.out.println("Количество дней парковки: " + daysCount);
                    int month = 0;
                    double total = 0;
                    double monthlyDeposit = 15000;
                    double interestRate = 0.07;
                    double targetAmount = 12000000;

                    while (true) {
                        month++;
                        total += monthlyDeposit;

                        if (month % 6 == 0) {
                            total += total * interestRate;
                        }


                        System.out.println("Месяц " + month + ", текущая сумма накоплений: " + total + " ₽");

                        if (total >= targetAmount) {
                            break;
                        }
                        int charge = 20;
                        int minute = 0;
                        int overheats = 0;

                        while (charge < 100 && overheats < 3) {
                            minute++;

                            if (minute % 10 == 0) {
                                overheats++;
                                System.out.println("Перегрев! Зарядка приостановлена на 2 минуты.");
                                minute += 2;
                                continue;
                            } else {
                                charge += 2;
                            }
                        }


                        if (overheats >= 3) {
                            System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%.");
                        } else {
                            System.out.println("Зарядка завершена. Текущий заряд: " + charge + "%.");
                        }

                        System.out.println("Время зарядки составило " + minute + " минут.");
                    }
                }
            }
        }
    }
}






