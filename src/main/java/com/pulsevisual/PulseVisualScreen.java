
package com.pulsevisual.client;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class PulseVisualScreen extends Screen {

    private static final int BLUE = 0xFF16B9F5;
    private static final int BG = 0xE8101728;
    private static final int PANEL = 0xEE17243A;
    private static final int ITEM = 0xFF263750;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int MUTED = 0xFF91A9C5;

    private static final String[] CATEGORIES = {
        "Visuals", "HUD", "Utilities",
        "Cosmetics", "Sounds", "Animations"
    };

    private static final String[][] MODULES = {
        {
            "Aspect Ratio", "Crosshair",
            "Full Bright", "Hitbox Customizer",
            "Particles", "Target ESP",
            "Trails", "Jump Circles",
            "Hit Color", "Block Overlay",
            "No Hurt Cam", "Arrow Nametag",
            "Star Glow", "Nebula", "Aurora"
        },
        {
            "Watermark", "Armor HUD",
            "Inventory HUD", "Potions",
            "Target HUD", "Keystrokes",
            "Coordinates", "Hit Counter",
            "Hotkeys", "Totem Bar",
            "Cooldowns", "Effect Notify"
        },
        {
            "Optimization", "Zoom",
            "Free Look", "Item Scroller",
            "Keybind Manager", "Command Safe",
            "Auto Reconnect", "Chest Sorter"
        },
        {
            "Emotes", "Capes",
            "Phrases", "Graffiti"
        },
        {
            "Custom Sounds", "Hit Sound",
            "Block Sounds", "Death Sound"
        },
        {
            "Swing Animation", "Viewmodel",
            "Grip", "Chat Animation",
            "Tab Animation", "Hotbar Animation"
        }
    };

    private int category = 0;
    private int scroll = 0;
    private int leftTab = 0;

    private int panelX;
    private int panelY;
    private int panelW;
    private int panelH;

    public PulseVisualScreen() {
        super(Text.literal("PULSE Visual"));
    }

    @Override
    public void render(
        DrawContext ctx,
        int mouseX,
        int mouseY,
        float delta
    ) {

        ctx.fill(0, 0, width, height, 0xB9000715);

        panelW = Math.min(width - 20, 850);
        panelH = Math.min(height - 20, 500);

        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;

        int leftW = Math.min(205, panelW / 3);
        int rightX = panelX + leftW + 10;

        // Main background
        ctx.fill(
            panelX, panelY,
            panelX + panelW, panelY + panelH,
            BG
        );

        ctx.fill(
            panelX, panelY,
            panelX + panelW, panelY + 3,
            BLUE
        );

        // Left panel
        ctx.fill(
            panelX + 8, panelY + 10,
            panelX + leftW, panelY + panelH - 10,
            PANEL
        );

        ctx.drawText(
            textRenderer,
            "PULSE / MENU",
            panelX + 18,
            panelY + 20,
            WHITE,
            true
        );

        drawButton(
            ctx, panelX + 14, panelY + 43,
            78, 22, "Markers", leftTab == 0
        );

        drawButton(
            ctx, panelX + 98, panelY + 43,
            85, 22, "Settings", leftTab == 1
        );

        if (leftTab == 0) {
            renderMarkers(ctx, panelX + 18, panelY + 80);
        } else {
            renderSettings(ctx, panelX + 18, panelY + 80);
        }

        // Right panel
        int rightW = panelX + panelW - rightX - 8;

        ctx.fill(
            rightX, panelY + 10,
            rightX + rightW, panelY + panelH - 10,
            PANEL
        );

        int tabW = Math.max(48, (rightW - 20) / 3);

        // Category tabs
        for (int i = 0; i < 6; i++) {
            int row = i / 3;
            int col = i % 3;

            drawButton(
                ctx,
                rightX + 10 + col * (tabW + 3),
                panelY + 20 + row * 26,
                tabW,
                22,
                CATEGORIES[i],
                category == i
            );
        }

        ctx.drawText(
            textRenderer,
            CATEGORIES[category],
            rightX + 12,
            panelY + 79,
            WHITE,
            true
        );

        ctx.drawText(
            textRenderer,
            "Client settings",
            rightX + 12,
            panelY + 92,
            MUTED,
            false
        );

        // Modules
        String[] modules = MODULES[category];

        int availableH = panelH - 145;
        int rows = Math.max(1, availableH / 34);
        int visible = rows * 2;

        int start = Math.min(
            scroll,
            Math.max(0, modules.length - visible)
        );

        int itemW = (rightW - 30) / 2;

        for (int i = start;
             i < Math.min(modules.length, start + visible);
             i++) {

            int index = i - start;
            int col = index / rows;
            int row = index % rows;

            int x = rightX + 10 + col * (itemW + 6);
            int y = panelY + 112 + row * 34;

            String id = CATEGORIES[category] + "." + modules[i];

            boolean enabled = PulseConfig.enabled(id);

            ctx.fill(
                x, y,
                x + itemW, y + 28,
                ITEM
            );

            ctx.drawText(
                textRenderer,
                modules[i],
                x + 8,
                y + 10,
                WHITE,
                false
            );

            drawToggle(
                ctx,
                x + itemW - 31,
                y + 7,
                enabled
            );
        }

        // Footer
        ctx.drawText(
            textRenderer,
            "by: cattemahedragrief",
            panelX + 15,
            panelY + panelH - 20,
            BLUE,
            false
        );

        String server = "d1.volte.cloud:25597";

        ctx.drawText(
            textRenderer,
            server,
            panelX + panelW
                - textRenderer.getWidth(server) - 15,
            panelY + panelH - 20,
            BLUE,
            false
        );
    }

    private void renderMarkers(
        DrawContext ctx,
        int x,
        int y
    ) {

        ctx.drawText(
            textRenderer,
            "Marker list",
            x, y, WHITE, true
        );

        for (int i = 0; i < 3; i++) {
            int yy = y + 24 + i * 42;

            ctx.fill(
                x, yy,
                x + 155, yy + 34,
                ITEM
            );

            ctx.drawText(
                textRenderer,
                "Marker " + (i + 1),
                x + 8, yy + 7,
                WHITE, false
            );

            ctx.drawText(
                textRenderer,
                "Saved location",
                x + 8, yy + 19,
                MUTED, false
            );
        }

        ctx.drawText(
            textRenderer,
            "Marker preview",
            x, y + 160,
            MUTED, false
        );
    }

    private void renderSettings(
        DrawContext ctx,
        int x,
        int y
    ) {

        ctx.drawText(
            textRenderer,
            "PULSE SETTINGS",
            x, y, WHITE, true
        );

        ctx.drawText(
            textRenderer,
            "Version: 1.0.0",
            x, y + 28, MUTED, false
        );

        ctx.drawText(
            textRenderer,
            "Minecraft: 1.21.11",
            x, y + 46, MUTED, false
        );

        ctx.drawText(
            textRenderer,
            "Menu key: RIGHT SHIFT",
            x, y + 64, MUTED, false
        );

        ctx.drawText(
            textRenderer,
            "Config: pulse-visual",
            x, y + 82, MUTED, false
        );
    }

    private void drawButton(
        DrawContext ctx,
        int x,
        int y,
        int w,
        int h,
        String label,
        boolean selected
    ) {

        ctx.fill(
            x, y,
            x + w, y + h,
            selected ? 0xFF155C91 : ITEM
        );

        if (selected) {
            ctx.fill(
                x, y,
                x + 2, y + h,
                BLUE
            );
        }

        int textW = textRenderer.getWidth(label);

        ctx.drawText(
            textRenderer,
            label,
            x + (w - textW) / 2,
            y + 7,
            WHITE,
            false
        );
    }

    private void drawToggle(
        DrawContext ctx,
        int x,
        int y,
        boolean enabled
    ) {

        ctx.fill(
            x, y,
            x + 27, y + 14,
            enabled ? BLUE : 0xFF53647A
        );

        int knobX = enabled ? x + 16 : x + 2;

        ctx.fill(
            knobX, y + 2,
            knobX + 10, y + 12,
            WHITE
        );
    }

    // Minecraft 1.21.11 mouse API
    @Override
    public boolean mouseClicked(Click click, boolean doubled) {

        if (click.button() != 0) {
            return super.mouseClicked(click, doubled);
        }

        double mouseX = click.x();
        double mouseY = click.y();

        int leftW = Math.min(205, panelW / 3);
        int rightX = panelX + leftW + 10;

        // Left tabs
        if (mouseY >= panelY + 43 &&
            mouseY <= panelY + 65) {

            if (mouseX >= panelX + 14 &&
                mouseX <= panelX + 92) {

                leftTab = 0;
                return true;
            }

            if (mouseX >= panelX + 98 &&
                mouseX <= panelX + 183) {

                leftTab = 1;
                return true;
            }
        }

        int rightW = panelX + panelW - rightX - 8;
        int tabW = Math.max(48, (rightW - 20) / 3);

        // Categories
        for (int i = 0; i < 6; i++) {

            int row = i / 3;
            int col = i % 3;

            int x = rightX + 10 + col * (tabW + 3);
            int y = panelY + 20 + row * 26;

            if (mouseX >= x && mouseX <= x + tabW &&
                mouseY >= y && mouseY <= y + 22) {

                category = i;
                scroll = 0;
                return true;
            }
        }

        // Module toggles
        int availableH = panelH - 145;
        int rows = Math.max(1, availableH / 34);
        int visible = rows * 2;
        int itemW = (rightW - 30) / 2;

        String[] modules = MODULES[category];

        int start = Math.min(
            scroll,
            Math.max(0, modules.length - visible)
        );

        for (int i = start;
             i < Math.min(modules.length, start + visible);
             i++) {

            int index = i - start;
            int col = index / rows;
            int row = index % rows;

            int x = rightX + 10 + col * (itemW + 6);
            int y = panelY + 112 + row * 34;

            if (mouseX >= x && mouseX <= x + itemW &&
                mouseY >= y && mouseY <= y + 28) {

                String id = CATEGORIES[category] + "." + modules[i];

                PulseConfig.setEnabled(
                    id,
                    !PulseConfig.enabled(id)
                );

                return true;
            }
        }

        return true;
    }

    @Override
    public boolean mouseScrolled(
        double mouseX,
        double mouseY,
        double horizontal,
        double vertical
    ) {

        int availableH = panelH - 145;
        int rows = Math.max(1, availableH / 34);
        int visible = rows * 2;

        int max = Math.max(
            0,
            MODULES[category].length - visible
        );

        scroll = Math.max(
            0,
            Math.min(
                max,
                scroll + (vertical < 0 ? 2 : -2)
            )
        );

        return true;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
