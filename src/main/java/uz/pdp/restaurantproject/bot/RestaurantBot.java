package uz.pdp.restaurantproject.bot;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;

public class RestaurantBot extends TelegramLongPollingBot {

    private static RestaurantBot instance;

    public static RestaurantBot getInstance() {
        if (instance == null) {
            instance = new RestaurantBot();
        }
        return instance;
    }


    public RestaurantBot() {
        super("8476604088:AAFdof23KL9Jrul86hejkgpxeQ4HrAzvc8g");
    }

    @Override
    public void onUpdateReceived(Update update) {

    }

    @Override
    public String getBotUsername() {
        return "@onlayntaklifbot";
    }
}
