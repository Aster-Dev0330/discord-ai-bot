discord-ai-bot/
├─ docs/
│  ├─ spec/
│  │  └─ project-spec-v0.1.md
│  │
│  ├─ roadmap/
│  │  └─ roadmap-v0.1.md
│  │
│  ├─ design/
│  │  ├─ class-design-v0.1.md
│  │  ├─ folder-structure.md
│  │  └─ event-flow.md
│  │
│  ├─ prompts/
│  │  ├─ personality-template.md
│  │  └─ prompt-design.md
│  │
│  ├─ ideas/
│  │  └─ future-features.md
│  │
│  └─ changelog/
│     └─ changelog-v0.1.md
│
├─ data/
│  └─ guilds/
│     └─ {guildId}/
│        └─ bots.json
│
├─ src/
│  └─ main/
│     ├─ java/
│     │  └─ com/
│     │     └─ limuru/
│     │        └─ discordaibot/
│     │           ├─ DiscordBotApp.java
│     │           │
│     │           ├─ discord/
│     │           │  ├─ DiscordEventListener.java
│     │           │  └─ CommandHandler.java
│     │           │
│     │           ├─ bot/
│     │           │  ├─ AIBot.java
│     │           │  ├─ AIBotProfile.java
│     │           │  ├─ AIBotBehavior.java
│     │           │  └─ AIBotManager.java
│     │           │
│     │           ├─ conversation/
│     │           │  ├─ ConversationService.java
│     │           │  ├─ ReactionDecider.java
│     │           │  └─ PromptBuilder.java
│     │           │
│     │           ├─ ai/
│     │           │  ├─ AIService.java
│     │           │  └─ DummyAIService.java
│     │           │
│     │           ├─ repository/
│     │           │  ├─ AIBotRepository.java
│     │           │  └─ JsonAIBotRepository.java
│     │           │
│     │           └─ config/
│     │              └─ AppConfig.java
│     │
│     └─ resources/
│        └─ application.properties
│
├─ .env
├─ .gitignore
├─ build.gradle
└─ settings.gradle