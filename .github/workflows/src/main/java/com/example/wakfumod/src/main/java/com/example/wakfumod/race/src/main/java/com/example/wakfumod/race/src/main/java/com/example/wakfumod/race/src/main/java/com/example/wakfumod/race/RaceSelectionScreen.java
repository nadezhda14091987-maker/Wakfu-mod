package com.example.wakfumod.race.client;

import com.example.wakfumod.race.PlayerRace;
import com.example.wakfumod.race.SelectRacePacket;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

public class RaceSelectionScreen extends Screen {

    public RaceSelectionScreen() {
        super(Component.literal("Выбор расы — Вакфу"));
    }

    @Override
    protected void init() {
        int buttonWidth = 160;
        int buttonHeight = 24;
        int centerX = (this.width - buttonWidth) / 2;
        int startY = this.height / 2 - 40;

        this.addRenderableWidget(Button.builder(
                        Component.literal("Иоп"),
                        btn -> chooseRace(PlayerRace.IOP))
                .bounds(centerX, startY, buttonWidth, buttonHeight)
                .build());

        this.addRenderableWidget(Button.builder(
                        Component.literal("Кра"),
                        btn -> chooseRace(PlayerRace.CRA))
                .bounds(centerX, startY + 32, buttonWidth, buttonHeight)
                .build());

        this.addRenderableWidget(Button.builder(
                        Component.literal("Энутроф"),
                        btn -> chooseRace(PlayerRace.ENUTROF))
                .bounds(centerX, startY + 64, buttonWidth, buttonHeight)
                .build());
    }

    private void chooseRace(PlayerRace race) {
        PacketDistributor.sendToServer(new SelectRacePacket(race.getId()));
        if (this.minecraft != null && this.minecraft.player != null) {
            this.minecraft.player.displayClientMessage(
                    Component.literal("Вы выбрали расу: " + race.getDisplayName()),
                    true
            );
        }
        this.onClose();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.drawCenteredString(
                this.font,
                this.title,
                this.width / 2,
                this.height / 2 - 68,
                0xFFFFFF
        );
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
