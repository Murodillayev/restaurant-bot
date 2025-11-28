package uz.pdp.restaurantproject.bot;

import lombok.SneakyThrows;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.LongPollingBot;

public class RestaurantBot extends TelegramLongPollingBot {
   private static RestaurantBot instance;

    public static LongPollingBot getInstance() {
        if (instance == null) {
            instance = new RestaurantBot();
        }
        return instance;
    }

    public RestaurantBot() {
        super("8476604088:AAFdof23KL9Jrul86hejkgpxeQ4HrAzvc8g");
    }

    @Override
    @SneakyThrows
    public void onUpdateReceived(Update update) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.enableMarkdown(true);
        sendMessage.setChatId(update.getMessage().getChatId());
        sendMessage.setText(update.getMessage().getText());
        execute(sendMessage);

    }

    @Override
    public String getBotUsername() {
        return "@onlayntaklifbot";
    }
}
