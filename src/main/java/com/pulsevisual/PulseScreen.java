package com.pulsevisual.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PulseScreen extends Screen {
    private static final int BLUE = 0xFF258BFF;
    private static final Map<String, List<String>> CATS = new LinkedHashMap<>();
    static {
        CATS.put("Visuals", List.of("Target ESP","Trails","Kill Effect","Jump Circles","China Hat","Hit Bubble","Hit Color","Block Overlay","Motion Blur","Custom Hand","World Particles","Atmosphere","World Customizer","Tab Customizer","Crosshair","Hitbox Customizer","Fullbright","Aspect Ratio","No Hurt Cam","No Totem Pop","Arrow Nametag","Star Glow","Nebula","Aurora","Galaxy","Sunset","Lava"));
        CATS.put("HUD", List.of("Watermark","Armor HUD","Inventory HUD","Potions","Cooldowns","Target HUD","Totem Bar","TNT Timer","Low HP","Hit Counter","Saturation","Hotkeys","Effect Notify","Keystrokes","Coordinates","Combo","Streamer Mode","Draggable HUD"));
        CATS.put("Utilities", List.of("Auto Eat","Auto Potion","Auto Respawn","Auto Reconnect","Auto Leave","Auto Invest","Auto Reissue","Auto Command","Fast Swap","ElytraSwap","ShiftTab","Item Scroller","Item Swap","Lock Slot","Totem Tracker","Auction Helper","Auc Helper","Mace Helper","FT Helper","HW Helper","HW Joiner","Predictions","Optimization","Zoom","Free Look","Fake Player","Chest Sorter","Command Safe","Alt Manager","Keybind Manager","Inventory Manager"));
        CATS.put("Cosmetics", List.of("Emotes","Graffiti","Phrases","Capes"));
        CATS.put("Sounds", List.of("Custom Sounds","Hit Sound","Kill Sound","Death Sound","Block Sounds"));
        CATS.put("Animations", List.of("Swing Animation","Viewmodel","Grip","Chat Animation","Tab Animation","Hotbar Animation"));
    }
    private String category = "Visuals";
    private int scroll;
    public PulseScreen() { super(Text.literal("pulse Visual")); }
    @Override protected void init() {
        clearChildren(); int x = Math.max(12, width / 2 - 220), y = Math.max(12, height / 2 - 150);
        int cy = y + 44;
        for (String cat : CATS.keySet()) { String chosen = cat;
            addDrawableChild(ButtonWidget.builder(Text.literal(cat), b -> { category = chosen; scroll = 0; init(); })
                .dimensions(x + 10, cy, 88, 20).build()); cy += 24; }
        List<String> list = CATS.get(category); int max = 8; int start = Math.min(scroll, Math.max(0, list.size() - max));
        int row = y + 48;
        for (int i = start; i < list.size() && i < start + max; i++) {
            String name = list.get(i), id = category + "." + name;
            addDrawableChild(ButtonWidget.builder(Text.literal((PulseConfig.enabled(id) ? "ON  " : "OFF ") + name), b -> {
                PulseConfig.setEnabled(id, !PulseConfig.enabled(id)); init();
            }).dimensions(x + 112, row, 190, 20).build()); row += 25;
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Save config"), b -> PulseConfig.save()).dimensions(x + 10, y + 270, 105, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> close()).dimensions(x + 350, y + 270, 80, 20).build());
    }
    @Override public void render(DrawContext ctx, int mx, int my, float delta) {
        renderBackground(ctx, mx, my, delta); int x = Math.max(12, width / 2 - 220), y = Math.max(12, height / 2 - 150);
        ctx.fill(x, y, x + 440, y + 300, 0xE9101724); ctx.fill(x, y, x + 440, y + 3, BLUE);
        ctx.drawText(textRenderer, "pulse Visual", x + 12, y + 12, 0xFFFFFFFF, true);
        ctx.drawText(textRenderer, "by: cattemahedragrief", x + 250, y + 12, 0xFF8CBFFF, false);
        ctx.drawText(textRenderer, "d1.volte.cloud:25597", x + 250, y + 25, 0xFF8CBFFF, false);
        ctx.drawText(textRenderer, category, x + 112, y + 32, BLUE, true); super.render(ctx, mx, my, delta);
    }
    @Override public boolean mouseScrolled(double mx, double my, double horizontal, double vertical) {
        int maxStart = Math.max(0, CATS.get(category).size() - 8);
        scroll = Math.max(0, Math.min(maxStart, scroll + (vertical < 0 ? 2 : -2))); init(); return true;
    }
    @Override public boolean shouldPause() { return false; }
}
