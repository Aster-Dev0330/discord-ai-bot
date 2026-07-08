package com.aster.discordaibot.discord;

import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class DiscordEventListener extends ListenerAdapter {

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        System.out.println("event received");

        String channelName = event.getChannel().getName();
        if (!channelName.equals("ai雑談")) {
            return;
        }

        if (event.getAuthor().isBot()) {
            System.out.println("bot message ignored");
            return;
        }

        String message = event.getMessage().getContentRaw();
        System.out.println("message: " + message);

        event.getChannel()
                .sendMessage("こんにちは！")
                .queue(
                        success -> System.out.println("reply sent"),
                        error -> {
                            System.out.println("reply failed");
                            error.printStackTrace();
                        });
    }
}