import data.Address;
import parcel.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(10);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(15);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(20);
    private static List<Trackable> trackableParcels = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.next());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    reportStatuses();
                    break;
                case 5:
                    showBox();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 – Показать статус посылок");
        System.out.println("5 – Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        System.out.println("Выберите тип посылки:");
        System.out.println("1 – Обычная");
        System.out.println("2 – Скоропортящаяся");
        System.out.println("3 – Хрупка");

        int parcelType = scanner.nextInt();

        System.out.println("Описание посылки:");
        String description = scanner.next();

        System.out.println("Вес посылки:");
        Double weight = scanner.nextDouble();

        System.out.println("Введите адресс доставки");
        System.out.println("Город: ");
        String city = scanner.next();
        System.out.println("Улица: ");
        String street = scanner.next();
        System.out.println("Номер дома: ");
        String house = scanner.next();
        System.out.println("Номер квартиры: ");
        String room = scanner.next();
        System.out.println("Индекс: ");
        String index = scanner.next();

        int sendDate = LocalDateTime.now().getDayOfMonth();
        switch (parcelType) {
            case 1: {
                StandardParcel standard = new StandardParcel(
                        description,
                        weight,
                        new Address(city, street, house, room, index),
                        sendDate
                );
                standardBox.addParcel(standard);
                break;
            }
            case 2: {
                System.out.println("Срок хранения:");
                int timeToLive = scanner.nextInt();
                PerishableParcel perishable = new PerishableParcel(
                        description,
                        weight,
                        new Address(city, street, house, room, index),
                        sendDate,
                        timeToLive
                );
                perishableBox.addParcel(perishable);
                break;
            }
            case 3: {
                FragileParcel trackableParcel = new FragileParcel(
                        description,
                        weight,
                        new Address(city, street, house, room, index),
                        sendDate
                );
                fragileBox.addParcel(trackableParcel);
                trackableParcels.add(trackableParcel);
                break;
            }
            default: {
                throw new IllegalArgumentException("Неверный тип посылки.");
            }
        }

    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        standardBox.getParcels().forEach(
                parcel -> {
                    parcel.packageItem();
                    parcel.deliver();
                }
        );

        fragileBox.getParcels().forEach(
                parcel -> {
                    parcel.packageItem();
                    parcel.deliver();
                }
        );

        perishableBox.getParcels().forEach(
                parcel -> {
                    parcel.packageItem();
                    parcel.deliver();
                }
        );
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        Double sum = standardBox.getParcels().stream().mapToDouble(Parcel::calculateDeliveryCost).sum()
                + fragileBox.getParcels().stream().mapToDouble(Parcel::calculateDeliveryCost).sum()
                + perishableBox.getParcels().stream().mapToDouble(Parcel::calculateDeliveryCost).sum();
        System.out.println("Стоимость доставки всех [%s] посылок: %s".formatted(allParcels.size(), sum));
    }

    private static void reportStatuses() {
        trackableParcels.forEach(
                trackable -> {
                    if (trackable instanceof FragileParcel) {
                        FragileParcel parcel = (FragileParcel) trackable;
                        System.out.println("Посылка %s. Введите новую локацию: ".formatted(parcel.getDescription()));
                        String newLocation = scanner.next();
                        trackable.reportStatus(newLocation);
                    }
                }
        );
    }

    private static void showBox() {
        System.out.println("Выберите тип коробки:");
        System.out.println("1 – Для обычных посылок");
        System.out.println("2 – Для скоропортящихся посылок");
        System.out.println("3 – Для хрупких посылок");

        int boxType = scanner.nextInt();

        switch (boxType) {
            case 1:
                standardBox.getParcels().forEach(
                        p -> System.out.println(p.getDescription())
                );
                break;
            case 2:
                fragileBox.getParcels().forEach(
                        p -> System.out.println(p.getDescription())
                );
                break;
            case 3:
                perishableBox.getParcels().forEach(
                        p -> System.out.println(p.getDescription())
                );
                break;
            default:
                System.out.println("Таких коробок нет(");
        }
    }

}

