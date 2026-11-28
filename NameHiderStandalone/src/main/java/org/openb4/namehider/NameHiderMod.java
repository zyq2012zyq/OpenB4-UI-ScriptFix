package org.openb4.namehider;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

import java.io.File;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Properties;

@Mod(modid = "b4namehider", name = "B4 Name Hider", version = "1.0.0",
        clientSideOnly = true, acceptedMinecraftVersions = "[1.8.9]")
public final class NameHiderMod {
    private static final String COMMAND = ".cname";
    private static volatile String replacement = "";
    private static NameHiderMod instance;
    private File settingsFile;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        settingsFile = new File(new File(Minecraft.getMinecraft().mcDataDir, "config"), "b4namehider.properties");
        load();
        instance = this;
    }

    public static String replaceName(String text) {
        if (text == null || text.isEmpty() || replacement.isEmpty()) return text;
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft.thePlayer == null) return text;
        String realName = minecraft.thePlayer.getName();
        if (realName == null || realName.isEmpty() || !text.contains(realName)) return text;
        return text.replace(realName, replacement.replace('&', '§'));
    }

    public static boolean handleCommand(String message) {
        if (instance == null || message == null || !message.regionMatches(true, 0, COMMAND, 0, COMMAND.length())) return false;
        if (message.length() > COMMAND.length() && !Character.isWhitespace(message.charAt(COMMAND.length()))) return false;

        String name = message.substring(COMMAND.length()).trim();
        if (name.isEmpty()) {
            say(replacement.isEmpty() ? "用法: .cname 名字" : "当前隐藏名称: " + replacement);
            return true;
        }
        replacement = name;
        instance.save();
        say("隐藏名称已设为: " + replacement);
        return true;
    }

    private static void say(String text) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft.thePlayer != null) {
            minecraft.thePlayer.addChatMessage(new ChatComponentText("§d[Name Hider] §r" + text));
        }
    }

    private void load() {
        if (!settingsFile.isFile()) return;
        Properties properties = new Properties();
        try (InputStreamReader reader = new InputStreamReader(Files.newInputStream(settingsFile.toPath()), StandardCharsets.UTF_8)) {
            properties.load(reader);
            replacement = properties.getProperty("name", "").trim();
        } catch (Exception e) {
            say("读取设置失败: " + e.getClass().getSimpleName());
        }
    }

    private void save() {
        try {
            Files.createDirectories(settingsFile.getParentFile().toPath());
            Properties properties = new Properties();
            properties.setProperty("name", replacement);
            try (OutputStreamWriter writer = new OutputStreamWriter(Files.newOutputStream(settingsFile.toPath()), StandardCharsets.UTF_8)) {
                properties.store(writer, "B4 Name Hider");
            }
        } catch (Exception e) {
            say("保存设置失败: " + e.getClass().getSimpleName());
        }
    }
}
