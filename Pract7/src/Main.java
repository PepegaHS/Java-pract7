import java.util.ArrayList;
import java.util.Scanner;

//на 3: Реализуйте приложение на тему, соответствующую вашему варианту.
// Ваше приложение должно вводить новый товар/услугу
// (модель должна быть сделана в соответствии с принципом ООП и содержать как минимум 5 атрибутов),
// просматривать имеющиеся товары, редактировать имеющиеся товары, удалять имеющиеся товары.
// Программа должна завершать работу только при выборе соответствующей функции в меню.
//
// на 4: Реализуйте модель пользователя в приложении. Сделайте авторизацию и регистрацию в приложении
//
//на 5: Реализуйте импорт и экспорт товаров в файл (txt, csv, БД, куда именно - на ваше усмотрение)
//19. Детский магазин - Скорбилин

public class Main
{
    public static void main(String[] args)
    {

        products[] productsList =
        {
        new products("Детский конструктор", "Игрушки", "LEGO", "Разноцветный", 3200, 12),
        new products("Кукла принцесса", "Игрушки", "Disney", "Розовый", 1800, 20),
        new products("Детская куртка", "Одежда", "Mothercare", "Синий", 4500, 8),
        new products("Кроссовки для мальчика", "Обувь", "Nike", "Черный", 3900, 6),
        new products("Книга сказок", "Книги", "Росмэн", "Многоцветный", 900, 25)
        };

        ArrayList<User> usersList = new ArrayList<>();
        boolean usrAuthed = false;

        Scanner input = new Scanner(System.in);
        int usraction;

        try
        {
            System.out.println("Выберите действие: \n" +
                    "\n1 - Регистрация " +
                    "\n2 - Авторизация " +
                    "\n3 - Просмотр товаров " +
                    "\n4 - Редактирование товаров " +
                    "\n5 - Удаление товаров" +
                    "\n6 - Экспорт товаров" +
                    "\n7 - Импорт товаров" +
                    "\n0 - Выход из приложения");
            usraction = input.nextInt();
        }
                catch (Exception e)
        {
            System.out.println("Ошибка ввода!");
            System.out.println("Выберите действие: ");
            usraction = input.nextInt();
        }

        while (usraction != 0)
        {
            int prID;
            switch (usraction)
            {
                case 1: // регистрация
                    usersList.add( User.register(usersList) );
                    break;

                case 2: // авторизация
                    usrAuthed = User.login(usersList);
                    break;

                case 3: // просмотр
                    System.out.println("---------------");
                    if (usrAuthed){
                        products.getProducts(productsList);
                    }
                    else{
                        System.out.println("Необходимо залогиниться!");
                    }
                    System.out.println("---------------");
                    break;

                case 4: // редактирование
                    System.out.println("---------------");
                    if (usrAuthed){
                        prID = products.getProduct(productsList);
                        products.editProduct(productsList, prID);
                    }
                    else{
                        System.out.println("Необходимо залогиниться!");
                    }
                    System.out.println("---------------");
                    break;

                case 5: // удаление
                    System.out.println("---------------");
                    if (usrAuthed){
                        prID = products.getProduct(productsList);
                        productsList = products.deleteProduct(productsList, prID);
                    }
                    else{
                        System.out.println("Необходимо залогиниться!");
                    }
                    System.out.println("---------------");
                    break;

                case 6: //экспорт в .csv
                    System.out.println("---------------");
                    if (usrAuthed){
                        products.export(productsList);
                    }
                    else{
                        System.out.println("Необходимо залогиниться!");
                    }
                    System.out.println("---------------");
                    break;

                case 7: //import
                    System.out.println("---------------");
                    if (usrAuthed){
                        productsList = products.importProducts("export\\products.csv");
                    }
                    else{
                        System.out.println("Необходимо залогиниться!");
                    }
                    System.out.println("---------------");
                    break;

            }

            try
            {
                System.out.println("Выберите действие: \n" +
                        "\n1 - Регистрация " +
                        "\n2 - Авторизация " +
                        "\n3 - Просмотр товаров " +
                        "\n4 - Редактирование товаров " +
                        "\n5 - Удаление товаров" +
                        "\n6 - Экспорт товаров" +
                        "\n7 - Импорт товаров" +
                        "\n0 - Выход из приложения");
                usraction = input.nextInt();
            }
            catch (Exception e)
            {
                System.out.println("Ошибка ввода!");
                System.out.println("Выберите действие: ");
                usraction = input.nextInt();
            }
        }
        input.close();
    }
}
