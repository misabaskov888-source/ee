package com.pulsevisual.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class PulseVisualScreen extends Screen {

    private static final int BLUE = 0xFF1677E8;
    private static final int PANEL = 0xE8171D29;
    private static final int PANEL_LIGHT = 0xFF202B3B;

    private static final String[] CATEGORIES = {
        "Visuals",
        "HUD",
        "Utilities",
        "Cosmetics",
        "Sounds",
        "Animations"
    };

    private static final String[] VISUALS = {
        "Target ESP",
        "Trails",
        "Jump Circles",
        "Hit Color",
        "Block Overlay",
        "Crosshair",
        "Fullbright",
        "No Hurt Cam",
        "Arrow Nametag",
        "Star Glow",
        "Nebula",
        "Aurora",
        "Galaxy",
        "Sunset",
        "Lava"
    };

    private int selectedCategory = 0;

    public PulseVisualScreen() {
        super(Text.literal("Pulse Visual"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {

        // Обычный фон без размытия
        context.fill(0, 0, width, height, 0xC0101520);

        int left = Math.max(12, (width - 520) / 2);
        int top = Math.max(12, (height - 330) / 2);
        int right = Math.min(width - 12, left + 520);
        int bottom = Math.min(height - 12, top + 330);

        // Основная панель
        context.fill(left, top, right, bottom, PANEL);
        context.fill(left, top, right, top + 3, BLUE);

        // Заголовок
        context.drawText(
            textRenderer,
            Text.literal("P  pulse Visual"),
            left + 18,
            top + 15,
            0xFFFFFFFF,
            true
        );

        context.drawText(
            textRenderer,
            Text.literal("CLIENT MENU  •  1.0.0"),
            left + 18,
            top + 34,
            0xFF8DA8C8,
            false
        );

        context.fill(
            left + 12,
            top + 56,
            right - 12,
            top + 57,
            0xFF34445B
        );

        // Категории
        int catY = top + 70;

        for (int i = 0; i < CATEGORIES.length; i++) {

            int y = catY + i * 34;

            int color = i == selectedCategory
                ? 0xFF174F91
                : PANEL_LIGHT;

            context.fill(
                left + 12,
                y,
                left + 142,
                y + 27,
                color
            );

            if (i == selectedCategory) {
                context.fill(
                    left + 12,
                    y,
                    left + 15,
                    y + 27,
                    BLUE
                );
            }

            context.drawText(
                textRenderer,
                Text.literal(CATEGORIES[i]),
                left + 23,
                y + 9,
                0xFFFFFFFF,
                false
            );
        }

        // Правая панель
        int contentX = left + 160;

        context.drawText(
            textRenderer,
            Text.literal(CATEGORIES[selectedCategory]),
            contentX,
            top + 70,
            0xFFFFFFFF,
            true
        );

        context.drawText(
            textRenderer,
            Text.literal("Client-side visual settings"),
            contentX,
            top + 87,
            0xFF91A6C0,
            false
        );

        String[] entries = selectedCategory == 0
            ? VISUALS
            : categoryPreview(selectedCategory);

        int colW = 164;

        for (int i = 0; i < entries.length; i++) {

            int col = i / 6;
            int row = i % 6;

            int x = contentX + col * (colW + 12);
            int y = top + 112 + row * 31;

            if (x + colW > right - 10 || y + 25 > bottom - 45) {
                continue;
            }

            context.fill(
                x,
                y,
                x + colW,
                y + 25,
                PANEL_LIGHT
            );

            context.drawText(
                textRenderer,
                Text.literal(entries[i]),
                x + 8,
                y + 8,
                0xFFEAF2FF,
                false
            );

            context.fill(
                x + colW - 25,
                y + 7,
                x + colW - 8,
                y + 18,
                0xFF52647A
            );
        }

        // Нижняя панель
        context.fill(
            left + 12,
            bottom - 37,
            right - 12,
            bottom - 36,
            0xFF34445B
        );

        context.drawText(
            textRenderer,
            Text.literal("by: cattemahedragrief"),
            left + 18,
            bottom - 25,
            0xFF79B5FF,
            false
        );

        String server = "d1.volte.cloud:25597";

        int serverWidth = textRenderer.getWidth(server);

        context.drawText(
            textRenderer,
            Text.literal(server),
            right - serverWidth - 18,
            bottom - 25,
            0xFF79B5FF,
            false
        );
    }

    private String[] categoryPreview(int category) {

        return switch (category) {

            case 1 -> new String[]{
                "Watermark",
                "Armor HUD",
                "Inventory HUD",
                "Potions",
                "Target HUD",
                "Keystrokes",
                "Coordinates",
                "Hit Counter",
                "Hotkeys",
                "Totem Bar"
            };

            case 2 -> new String[]{
                "Optimization",
                "Zoom",
                "Free Look",
                "Item Scroller",
                "Keybind Manager",
                "Command Safe"
            };

            case 3 -> new String[]{
                "Emotes",
                "Capes",
                "Phrases",
                "Graffiti"
            };

            case 4 -> new String[]{
                "Custom Sounds",
                "Hit Sound",
                "Block Sounds",
                "Death Sound"
            };

            default -> new String[]{
                "Swing Animation",
                "Viewmodel",
                "Grip",
                "Chat Animation",
                "Tab Animation",
                "Hotbar Animation"
            };
        };
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
