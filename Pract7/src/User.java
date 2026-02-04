import java.util.ArrayList;
import java.util.Scanner;

public class User
{
    String username;
    String password;

    public User(String username, String password)
    {
        this.username = username;
        this.password = password;
    }

    public static User register(ArrayList<User> usersList)
    {
        Scanner input = new Scanner(System.in);

        User newUser = new User("", "");

        String username;
        String password;

        boolean usrExist = false;


        System.out.println("Введите имя пользователя (логин): ");
        username = input.nextLine();

        System.out.println("Введите пароль: ");
        password = input.nextLine();

        for (var  user : usersList){
            if (user.username.equals(username)){
                System.out.println("Пользователь уже существует!");
                usrExist = true;
            }
        }

        while (username.isEmpty()  || password.isEmpty() || usrExist){

            usrExist = false;

            System.out.println("Введите имя пользователя (логин): ");
            username = input.nextLine();

            System.out.println("Введите пароль: ");
            password = input.nextLine();

            for (var  user : usersList){
                if (user.username.equals(username)){
                    System.out.println("Пользователь уже существует!");
                    usrExist = true;
                }
            }
        }

        System.out.println("Пользователь успешно зарегистрирован!");
        newUser.password = password;
        newUser.username = username;
        return newUser;
    }

    public static Boolean login(ArrayList<User> usersList){
        Scanner input = new Scanner(System.in);

        boolean auth = false;

        System.out.println("Введите имя пользователя (логин): ");
        String username = input.nextLine();

        System.out.println("Введите пароль: ");
        String password = input.nextLine();

        for (var user : usersList){
            if (user.username.equals(username) && user.password.equals(password)){
                System.out.println("Успешная авторизация под пользователем "+user.username+"!");
                auth = true;
            }
            else{
                auth = false;
            }
        }
        if (!auth)
        {
            System.out.println("Неверный логин или пароль!");
        }
        return auth;
    }
}