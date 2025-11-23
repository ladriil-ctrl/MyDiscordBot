import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class Main {
    public static void main(String[] args) throws Exception {
        JDA jda = JDABuilder.createDefault("YOUR_TOKEN_HERE")
                .addEventListeners(new BotEvents())
                .build();

        jda.awaitReady();
        System.out.println("Bot is online!");
    }
}

class BotEvents extends ListenerAdapter {

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {

        // لمنع البوت من الرد على نفسه
        if (event.getAuthor().isBot()) return;

        String msg = event.getMessage().getContentRaw();

        if (msg.equalsIgnoreCase("ping")) {
            event.getChannel().sendMessage("pong!").queue();
        }

        if (msg.equalsIgnoreCase("hello")) {
            event.getChannel().sendMessage("Hello there!").queue();
        }
    }
}
