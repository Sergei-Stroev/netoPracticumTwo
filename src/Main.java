import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] products = {"Хлеб", "Яблоки", "Молоко"};
        int[] price = {30, 210, 85};

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i] + ": " + price[i] + " руб");
        }

        int productSum = 0;
        String[] cart = new String[products.length];
        int[] cartPrice = new int[price.length];
        int[] cartPiece = new int[3];
        int count = 0;

        while (true) {
            printMenu();
            String input = scanner.nextLine();

            if (input.equals("end")) {
                break;
            }

            String[] parts = input.split(" ");
            int productNumber = Integer.parseInt(parts[0]);
            int productCount = Integer.parseInt(parts[1]);


            productSum += price[productNumber - 1] * productCount;

            cart[count] = products[productNumber - 1];
            cartPrice[count] = price[productNumber - 1];
            cartPiece[count] = productCount;
            count++;

            System.out.println("Ваша корзина");

            for (int i = 0; i < cart.length; i++) {

                if (cart[i] == null) {
                    break;
                } else {
                    int cartItemSum = cartPiece[i] * cartPrice[i];

                    System.out.println(cart[i] + " "
                            + cartPiece[i] + "шт " + cartPrice[i] + " руб/шт "
                            + cartItemSum + " руб в сумме");
                }
            }

            System.out.println("Итог: " + productSum);
        }
    }

    public static void printMenu() {
        System.out.print("Выберите товар и количество или введите 'end': ");
    }
}