package dev.worldmind.ai.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** First UI prototype. Choices are local only; no AI is spawned yet. */
public final class AiCallScreen extends Screen {
    private String bodyMode = "PLAYER_BODY";
    private String permission = "BASIC";
    private EditBox roleInput;
    private Component status = Component.literal("Bu geliştirme sürümünde AI henüz dünyaya eklenmez.");

    public AiCallScreen() {
        super(Component.literal("WorldMind AI"));
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int top = this.height / 2 - 92;

        this.addRenderableWidget(Button.builder(bodyLabel(), button -> {
            bodyMode = bodyMode.equals("PLAYER_BODY") ? "BODYLESS" : "PLAYER_BODY";
            button.setMessage(bodyLabel());
        }).bounds(center - 100, top, 200, 20).build());

        this.addRenderableWidget(Button.builder(permissionLabel(), button -> {
            permission = switch (permission) {
                case "BASIC" -> "MEDIUM";
                case "MEDIUM" -> "HIGH";
                default -> "BASIC";
            };
            button.setMessage(permissionLabel());
        }).bounds(center - 100, top + 26, 200, 20).build());

        roleInput = new EditBox(this.font, center - 100, top + 58, 200, 20, Component.literal("AI rolü"));
        roleInput.setMaxLength(500);
        roleInput.setHint(Component.literal("Örn: Köyün koruyucususun..."));
        this.addRenderableWidget(roleInput);

        this.addRenderableWidget(Button.builder(Component.literal("Seçimleri kontrol et"), button -> {
            String role = roleInput.getValue().isBlank() ? "(rol girilmedi)" : roleInput.getValue();
            status = Component.literal("Tür: " + bodyMode + " | İzin: " + permission + " | Rol: " + role);
        }).bounds(center - 100, top + 88, 200, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Kapat"), button -> onClose())
                .bounds(center - 100, top + 118, 200, 20).build());
    }

    private Component bodyLabel() {
        return Component.literal("AI türü: " + (bodyMode.equals("PLAYER_BODY") ? "Fiziksel" : "Bedensiz"));
    }

    private Component permissionLabel() {
        return Component.literal("İzin: " + switch (permission) {
            case "MEDIUM" -> "Orta";
            case "HIGH" -> "Yüksek";
            default -> "Basit";
        } + " (değiştir)");
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
        int center = this.width / 2;
        int top = this.height / 2 - 122;
        graphics.drawCenteredString(this.font, this.title, center, top, 0xFFFFFF);
        graphics.drawCenteredString(this.font, "AI oluşturma arayüzü - ilk prototip", center, top + 14, 0xA0A0A0);
        graphics.drawCenteredString(this.font, status, center, top + 151, 0xFFE08A);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}