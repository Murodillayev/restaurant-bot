package uz.pdp.restaurantproject.bot;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;


@WebListener
public class BotInitializer implements ServletContextListener {
    private final Logger log = LoggerFactory.getLogger(BotInitializer.class);

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        try {
            TelegramBotsApi api = new TelegramBotsApi(DefaultBotSession.class);
            api.registerBot(RestaurantBot.getInstance());
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}
