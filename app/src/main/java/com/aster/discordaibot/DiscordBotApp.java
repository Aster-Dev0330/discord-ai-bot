package com.aster.discordaibot;

import com.aster.discordaibot.discord.DiscordEventListener;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;

public class DiscordBotApp {
    public static void main(String[] args) throws Exception {
        String token = System.getenv("DISCORD_BOT_TOKEN");

        if (token == null || token.isBlank()) {
            System.out.println("DISCORD_BOT_TOKEN is not set.");
            return;
        }

        JDA jda = JDABuilder.createDefault(token)
            .enableIntents(GatewayIntent.MESSAGE_CONTENT)
            .addEventListeners(new DiscordEventListener())
            .build();

        jda.awaitReady();

        System.out.println("Discord bot connected successfully.");
    }
}