package com.kali.client.gui;

import com.kali.client.config.KaliConfig;
import com.kali.client.module.Module;
import com.kali.client.module.ModuleManager;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.List;

public final class KaliClickGui extends Screen {
    private static final int BG = 0xEE090A10;
    private static final int PANEL = 0xFF11131D;
    private static final int PANEL2 = 0xFF191C29;
    private static final int RED = 0xFFE33B50;
    private static final int TEXT = 0xFFF2F2F7;
    private static final int MUTED = 0xFF9296A8;

    private String category = "Combat";
    private String search = "";
    private int scroll = 0;

    public KaliClickGui() {
        super(Component.literal("KALI CLIENT"));
    }

    private int visibleRows() {
        int top = Math.max(18, (height - 470) / 2);
        int bottom = Math.min(height - 18, top + 470);
        return Math.max(1, Math.min(11, (bottom - top - 126) / 29));
    }

    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float delta) {}

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double sx, double sy) {
        int max = Math.max(0, ModuleManager.inCategory(category).size() - visibleRows());
        scroll = Math.max(0, Math.min(max, scroll - (int) Math.signum(sy)));
        return true;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fill(0, 0, width, height, 0x99000000);
        int left = Math.max(18, (width - 760) / 2);
        int top = Math.max(18, (height - 470) / 2);
        int right = Math.min(width - 18, left + 760);
        int bottom = Math.min(height - 18, top + 470);

        g.fill(left, top, right, bottom, BG);
        g.fill(left, top, right, top + 5, RED);
        g.fill(left + 12, top + 18, left + 174, bottom - 14, PANEL);
        g.drawString(font, "KALI", left + 24, top + 22, RED, false);
        g.drawString(font, "CLIENT  /  1.1.0", left + 70, top + 24, MUTED, false);
        g.drawString(font, "RIGHT SHIFT  •  CLOSE", right - 160, top + 25, MUTED, false);

        int catY = top + 62;
        for (String cat : ModuleManager.categories()) {
            boolean selected = cat.equals(category);
            int y = catY;
            g.fill(left + 20, y - 5, left + 166, y + 17, selected ? 0xFF35202B : PANEL);
            if (selected) g.fill(left + 20, y - 5, left + 23, y + 17, RED);
            g.drawString(font, cat, left + 31, y, selected ? TEXT : MUTED, false);
            catY += 25;
        }

        int contentX = left + 190;
        g.drawString(font, category.toUpperCase(), contentX, top + 25, TEXT, false);
        g.drawString(font, "50 MODULES  •  CLICK TO TOGGLE", contentX, top + 43, MUTED, false);
        g.fill(contentX, top + 61, right - 18, top + 86, PANEL2);
        g.drawString(font, search.isEmpty() ? "Search modules... (type to filter)" : "Search: " + search,
                contentX + 9, top + 70, search.isEmpty() ? MUTED : TEXT, false);

        List<Module> modules = ModuleManager.all().stream()
                .filter(m -> m.category().equals(category))
                .filter(m -> search.isBlank() || m.name().toLowerCase().contains(search.toLowerCase())
                        || m.description().toLowerCase().contains(search.toLowerCase()))
                .toList();

        int rowY = top + 98;
        int visible = 0;
        for (int i = scroll; i < modules.size() && visible < visibleRows(); i++, visible++) {
            Module module = modules.get(i);
            int y = rowY + visible * 29;
            boolean hover = mouseX >= contentX && mouseX <= right - 20 && mouseY >= y - 3 && mouseY <= y + 23;
            g.fill(contentX, y - 3, right - 20, y + 23, hover ? PANEL2 : PANEL);
            g.drawString(font, module.name(), contentX + 9, y + 2, TEXT, false);
            g.drawString(font, module.description(), contentX + 9, y + 13, MUTED, false);
            int bx = right - 73;
            g.fill(bx, y + 3, bx + 42, y + 17, module.enabled() ? RED : 0xFF393D4A);
            g.drawString(font, module.enabled() ? "ON" : "OFF", bx + 10, y + 6, TEXT, false);
        }
        g.drawString(font, "Enabled: " + ModuleManager.all().stream().filter(Module::enabled).count()
                + " / 50", contentX, bottom - 25, MUTED, false);
        g.drawString(font, "KALI CLIENT  •  CONFIG AUTO-SAVES", right - 235, bottom - 25, RED, false);
        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x(), mouseY = event.y();
        int button = event.button();
        if (button != 0) return super.mouseClicked(event, doubleClick);
        int left = Math.max(18, (width - 760) / 2);
        int top = Math.max(18, (height - 470) / 2);
        int catY = top + 62;
        for (String cat : ModuleManager.categories()) {
            if (mouseX >= left + 20 && mouseX <= left + 166 && mouseY >= catY - 5 && mouseY <= catY + 17) {
                category = cat;
                scroll = 0;
                return true;
            }
            catY += 25;
        }
        int contentX = left + 190;
        int rowY = top + 98;
        List<Module> modules = ModuleManager.all().stream()
                .filter(m -> m.category().equals(category))
                .filter(m -> search.isBlank() || m.name().toLowerCase().contains(search.toLowerCase())
                        || m.description().toLowerCase().contains(search.toLowerCase()))
                .toList();
        for (int i = scroll; i < modules.size() && i < scroll + visibleRows(); i++) {
            int y = rowY + (i - scroll) * 29;
            if (mouseX >= contentX && mouseX <= Math.min(width - 18, left + 760) - 20 && mouseY >= y - 3 && mouseY <= y + 23) {
                modules.get(i).toggle();
                KaliConfig.save();
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int keyCode = event.key();
        if (keyCode == 256 || keyCode == 344) {
            onClose();
            return true;
        }
        if (keyCode == 265) { scroll = Math.max(0, scroll - 1); return true; }
        if (keyCode == 264) {
            int size = ModuleManager.inCategory(category).size();
            scroll = Math.min(Math.max(0, size - visibleRows()), scroll + 1);
            return true;
        }
        if (keyCode == 259 && !search.isEmpty()) {
            search = search.substring(0, search.length() - 1);
            scroll = 0;
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        char chr = (char) event.codepoint();
        if (Character.isLetterOrDigit(chr) || chr == ' ' || chr == '-') {
            search += chr;
            scroll = 0;
            return true;
        }
        return super.charTyped(event);
    }

    @Override
    public void onClose() {
        KaliConfig.save();
        if (minecraft != null) minecraft.setScreen(null);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
