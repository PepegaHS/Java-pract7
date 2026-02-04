import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;



public class products {
    String Title; //название
    String Category; // категория товара
    String Make; // изготовитель
    String Color; // цвет
    int Price; // цена
    int AmtLeft; //кол-во


    public products(String title, String category, String make, String color, int price, int amtLeft) {
        this.Title = title;
        this.Category = category;
        this.Make = make;
        this.Color = color;
        this.Price = price;
        this.AmtLeft = amtLeft;
    }


    public static int getProducts(products[] productsList) {
        int i = 1;
        for (var product : productsList) {
            System.out.println(i + ". Название: " + product.Title + ", производитель: " + product.Make + " , цвет: " + product.Color + ", цена: " + product.Price + ", осталось: " + product.AmtLeft + ".");
            i++;
        }
        return i;
    }

    private static String[] parseCSVLine(String line) {
        ArrayList<String> fields = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    sb.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                fields.add(sb.toString());
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }

        fields.add(sb.toString());
        return fields.toArray(new String[0]);
    }

// ------------------- вспомогательные методоны

    public static int countProducts(products[] productsList) {
        int pr_len;
        return pr_len =  productsList.length;
    }

    public void Print() {
        System.out.println("Название: " + this.Title + ", производитель: " + this.Make + " , цвет: " + this.Color + ", цена: " + this.Price + ", осталось: " + this.AmtLeft + ".");
    }


    public static int getProduct(products[] productsList) {
        Scanner input = new Scanner(System.in);
        int i;
        try {
            System.out.println("Введите номер товара, который вы желаете удалить/изменить: ");
            i = input.nextInt();
            i -= 1;
        } catch (Exception e) {
            System.out.println("Ошибка ! " + e.getMessage());
            i = input.nextInt();
            System.out.println("Введите номер товара, который вы желаете удалить или изменить: ");
            i -= 1;
        }


        int pr_len = countProducts(productsList);

        if (i < 0 || i > pr_len) {
            System.out.println("Неверный номер!");

            try {
                i = input.nextInt();
                System.out.println("Введите номер товара, который вы желаете УДАЛИТЬ: ");
                i -= 1;
            } catch (Exception e) {
                System.out.println("Ошибка ! " + e.getMessage());
                i = input.nextInt();
                System.out.println("Введите номер товара, который вы желаете УДАЛИТЬ (Чтобы отменить - 0) ");
                i -= 1;
            }
        }
        return i;
    }


// --------------------- основные ярик методоны

    public static void editProduct(products[] productsList, int productIndex) {
        Scanner input = new Scanner(System.in);
        System.out.println("Выбранный товар для изменения: ");
        productsList[productIndex].Print();
        int usrDec = 0;
        System.out.println("Подтвердить выбор? (1 - да, 0 - нет) ");

        try {
            usrDec = input.nextInt();
        } catch (Exception e) {
            System.out.println("Ошибка! Введите заного: ");
        }

        switch (usrDec) {
            case 1:
                System.out.println("1 - Название, 2- Категория, 3 - Производитель, 4 - Цвет, 5 - Цена, 6 - Количество");
                int option = input.nextInt();
                String title;
                int number;

                if (option == 1) {
                    System.out.println("Введите новое значение: ");
                    title = input.next();
                    productsList[productIndex].Title = title;

                } else if (option == 2) {
                    System.out.println("Введите новое значение: ");
                    title = input.next();
                    productsList[productIndex].Category = title;

                } else if (option == 3) {
                    System.out.println("Введите новое значение: ");
                    title = input.next();
                    productsList[productIndex].Make = title;

                } else if (option == 4) {
                    System.out.println("Введите новое значение: ");
                    title = input.next();
                    productsList[productIndex].Color = title;

                } else if (option == 5) {
                    System.out.println("Введите новое значение: ");
                    try {
                        number = input.nextInt();
                    } catch (Exception e) {
                        System.out.println("Введите новое значение: ");
                        number = input.nextInt();
                    }
                    productsList[productIndex].Price = number;

                } else if (option == 6) {
                    System.out.println("Введите новое значение: ");
                    try {
                        number = input.nextInt();
                    } catch (Exception e) {
                        System.out.println("Введите новое значение: ");
                        number = input.nextInt();
                    }
                    productsList[productIndex].AmtLeft = number;
                } else {
                    System.out.println("Неверный выбор!");
                }
                break;
            case 0:
                break;
            default:
                System.out.println("Неверный выбор!");
                }
        }

        public static products[] deleteProduct (products[] productsList,int productIndex)
        {
            Scanner input = new Scanner(System.in);
            System.out.println("Выбранный товар для удаления: ");
            productsList[productIndex].Print();
            int usrDec = 0;
            System.out.println("Подтвердить выбор? (1 - да, 0 - нет) ");

            try {
                usrDec = input.nextInt();
            } catch (Exception e) {
                System.out.println("Ошибка! Введите заного: ");
            }

            switch (usrDec)
            {
                case 1:
                    ArrayList<products> list = new ArrayList<>(Arrays.asList(productsList));
                    list.remove(productIndex);
                    productsList = list.toArray(new products[0]);
                    System.out.println("Удаление успешно завершено!");
                    break;
                case 0:
                    System.out.println("Операция отменена");
                    break;
                default:
                    System.out.println("Неверный выбор! Введите заного:");
                    break;
            }
            return productsList;
        }


    public static void export(products[] productsList) {
        File folder = new File("export");
        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(folder, "products.csv");

        try (FileWriter writer = new FileWriter(file)) {

            // Заголовки
            writer.write("Title,Category,Make,Color,Price,AmtLeft\n");

            for (products p : productsList) {
                writer.write(
                        p.Title + "," +
                                p.Category + "," +
                                p.Make + "," +
                                p.Color + "," +
                                p.Price + "," +
                                p.AmtLeft + "\n"
                );
            }

            System.out.println("CSV успешно создан: " + file.getAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static products[] importProducts(String filePath) {
        ArrayList<products> list = new ArrayList<>();

        File file = new File(filePath);
        if (!file.exists()) {
            System.err.println("Файл не найден: " + file.getAbsolutePath());
            return new products[0];
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                String[] fields = parseCSVLine(line);

                if (fields.length < 6) {
                    System.err.println("Строка пропущена (не хватает полей): " + line);
                    continue;
                }

                String title = fields[0];
                String category = fields[1];
                String make = fields[2];
                String color = fields[3];
                int price = Integer.parseInt(fields[4]);
                int amtLeft = Integer.parseInt(fields[5]);

                list.add(new products(title, category, make, color, price, amtLeft));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Успешно!");
        return list.toArray(new products[0]);
    }
}