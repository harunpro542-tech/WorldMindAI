package dev.worldmind.ai.config;

import net.minecraftforge.common.ForgeConfigSpec;

/** Server-side configuration. API keys are never sent in client packets. */
public final class AiConfig {
    public static final ForgeConfigSpec SERVER_SPEC;
    public static final ForgeConfigSpec.EnumValue<Provider> PROVIDER;
    public static final ForgeConfigSpec.ConfigValue<String> GROQ_API_KEY;
    public static final ForgeConfigSpec.ConfigValue<String> GEMINI_API_KEY;
    public static final ForgeConfigSpec.ConfigValue<String> GROQ_MODEL;
    public static final ForgeConfigSpec.ConfigValue<String> GEMINI_MODEL;
    public static final ForgeConfigSpec.IntValue REQUEST_TIMEOUT_SECONDS;
    public static final ForgeConfigSpec.IntValue MAX_REQUESTS_PER_MINUTE;
    public static final ForgeConfigSpec.IntValue MEMORY_SUMMARY_INTERVAL;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("provider");
        PROVIDER = builder.comment("Preferred provider; automatic routing is planned.")
                .defineEnum("provider", Provider.GROQ, Provider.values());
        GROQ_API_KEY = builder.comment("Keep private; never publish this config.")
                .define("groqApiKey", "");
        GEMINI_API_KEY = builder.comment("Keep private; never publish this config.")
                .define("geminiApiKey", "");
        GROQ_MODEL = builder.define("groqModel", "llama-3.3-70b-versatile");
        GEMINI_MODEL = builder.define("geminiModel", "gemini-2.5-flash");
        builder.pop();

        builder.push("reliability");
        REQUEST_TIMEOUT_SECONDS = builder.defineInRange("requestTimeoutSeconds", 25, 5, 120);
        MAX_REQUESTS_PER_MINUTE = builder.defineInRange("maxRequestsPerMinute", 20, 1, 120);
        MEMORY_SUMMARY_INTERVAL = builder.defineInRange("memorySummaryInterval", 12, 3, 100);
        builder.pop();
        SERVER_SPEC = builder.build();
    }

    public enum Provider { GROQ, GEMINI, AUTOMATIC }
    private AiConfig() {}
}