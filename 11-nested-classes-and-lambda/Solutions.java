/*
 * Solutions - Nested classes and lambdas
 * Run from this folder with JDK 25.
 * javac Solutions.java
 * java Solutions
 */

import java.util.ArrayList; // Use the short name for the list in question 9.

public class Solutions {
    public static void main(String[] args) {
        question1();
        question2();
        question3();
        question4();
        question5();
        question6();
        question7();
        question8();
        question9();
        question10();
    }

    private static void question1() {
        System.out.println("Question 1 - Map legend");
        Atlas.Legend key = new Atlas.Legend();
        System.out.println(key.symbol);
    }
    // Output (JDK 25)
    // Question 1 - Map legend
    // River

    private static void question2() {
        System.out.println("Question 2 - Book loan");
        Library library = new Library();
        Library.Loan loan = library.new Loan();
        loan.borrow();
        loan.borrow();
        System.out.println("Books left " + library.books);
    }
    // Output (JDK 25)
    // Question 2 - Book loan
    // Books left 2

    private static void question3() {
        System.out.println("Question 3 - Weight label");
        Bag.Label label = new Bag.Label();
        System.out.println(label.text(new Bag()));
    }
    // Output (JDK 25)
    // Question 3 - Weight label
    // 250 g

    private static void question4() {
        System.out.println("Question 4 - Desk tickets");
        String prefix = "D";
        class Ticket {
            int number;

            Ticket(int number) {
                this.number = number;
            }

            void print() {
                System.out.println(prefix + number);
            }
        }
        new Ticket(7).print();
        new Ticket(8).print();
    }
    // Output (JDK 25)
    // Question 4 - Desk tickets
    // D7
    // D8

    private static void question5() {
        System.out.println("Question 5 - Two reminders");
        String event = "Quiz";
        Runnable first = new Runnable() {
            @Override
            public void run() {
                System.out.println(event + " today");
            }
        };
        Runnable second = () -> System.out.println(event + " today");
        first.run();
        second.run();
    }
    // Output (JDK 25)
    // Question 5 - Two reminders
    // Quiz today
    // Quiz today

    private static void question6() {
        System.out.println("Question 6 - Room limits");
        Hall hall = new Hall();
        Hall.Room room = hall.new Room();
        room.print(25);
    }
    // Output (JDK 25)
    // Question 6 - Room limits
    // 25
    // 40
    // 90

    private static void question7() {
        System.out.println("Question 7 - Bonus rule");
        Rule bonus = new Bonus();
        System.out.println(bonus.apply(17));
    }
    // Output (JDK 25)
    // Question 7 - Bonus rule
    // 22

    private static void question8() {
        System.out.println("Question 8 - Delivery bill");
        int delivery = 20;
        Bill order = (quantity, price) -> {
            int subtotal = quantity * price;
            return subtotal + delivery;
        };
        System.out.println(order.total(3, 15));
    }
    // Output (JDK 25)
    // Question 8 - Delivery bill
    // 65

    private static void question9() {
        System.out.println("Question 9 - Available seats");
        ArrayList<Integer> seats = new ArrayList<>();
        seats.add(2);
        seats.add(5);
        seats.add(3);
        seats.add(0);
        SeatTest enough = count -> count >= 3;
        seats.forEach(count -> {
            if (enough.check(count)) {
                System.out.println(count);
            }
        });
    }
    // Output (JDK 25)
    // Question 9 - Available seats
    // 5
    // 3

    private static void question10() {
        System.out.println("Question 10 - Gate report");
        Gate first = new Gate();
        Gate second = new Gate();
        Gate.Scanner east = first.new Scanner();
        Gate.Scanner west = second.new Scanner();
        Runnable report = () -> System.out.println("First gate " + first.count);
        east.scan();
        east.scan();
        west.scan();
        report.run(); // The reference stays fixed while the count changes.
    }
    // Output (JDK 25)
    // Question 10 - Gate report
    // First gate 2

    // Question 1
    static class Atlas {
        static class Legend {
            String symbol = "River";
        }
    }

    // Question 2
    static class Library {
        private int books = 4;

        class Loan {
            void borrow() {
                books--;
            }
        }
    }

    // Question 3
    static class Bag {
        static String unit = "g";
        int weight = 250;

        static class Label {
            String text(Bag bag) {
                return bag.weight + " " + unit;
            }
        }
    }

    // Question 6
    static class Hall {
        int limit = 90;

        class Room {
            int limit = 40;

            void print(int limit) {
                System.out.println(limit);
                System.out.println(this.limit);
                System.out.println(Hall.this.limit);
            }
        }
    }

    // Question 7
    @FunctionalInterface
    interface Rule {
        int apply(int value);
    }

    static class Bonus implements Rule {
        @Override
        public int apply(int value) {
            return value + 5;
        }
    }

    // Question 8
    @FunctionalInterface
    interface Bill {
        int total(int quantity, int price);
    }

    // Question 9
    @FunctionalInterface
    interface SeatTest {
        boolean check(int count);
    }

    // Question 10
    static class Gate {
        private int count;

        class Scanner {
            void scan() {
                count++;
            }
        }
    }
}
