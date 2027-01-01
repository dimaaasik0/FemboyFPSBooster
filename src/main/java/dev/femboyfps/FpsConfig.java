package dev.femboyfps;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class FpsConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("femboy-fps-booster.properties");
    private static final int[] PRESETS = buildPresets();
    private static int presetIndex = 5; // 360 FPS

    private FpsConfig() {}

    private static int[] buildPresets() {
        int[] values = new int[0];
        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();
        for (int v : new int[]{30, 60, 120, 144, 240, 360, 500, 1000}) list.add(v);
        for (int v = 2000; v <= 10000; v += 1000) list.add(v);
        for (int v = 20000; v <= 100000; v += 10000) list.add(v);
        for (int v = 200000; v <= 1000000; v += 100000) list.add(v);
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void load() {
        if (!Files.exists(FILE)) return;
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(FILE)) {
            p.load(in);
            int wanted = Integer.parseInt(p.getProperty("fps", "360"));
            for (int i = 0; i < PRESETS.length; i++) if (PRESETS[i] == wanted) presetIndex = i;
        } catch (Exception ignored) { presetIndex = 5; }
        applyToGame();
    }

    public static int getFps() { return PRESETS[presetIndex]; }
    public static int getIndex() { return presetIndex; }
    public static int getCount() { return PRESETS.length; }
    public static void previous() { presetIndex = Math.max(0, presetIndex - 1); applyToGame(); save(); }
    public static void next() { presetIndex = Math.min(PRESETS.length - 1, presetIndex + 1); applyToGame(); save(); }

    public static void applyToGame() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null) {
            // Vanilla's video option tops out at its built-in "Unlimited" value.
            // Values above 250 therefore mean uncapped rendering, not a guaranteed numeric FPS.
            client.options.getMaxFps().setValue(getFps() > 250 ? 260 : getFps());
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("fps", Integer.toString(getFps()));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) { p.store(out, "Femboy FPS Booster settings"); }
        } catch (IOException e) {
            System.err.println("[Femboy FPS Booster] Could not save config: " + e.getMessage());
        }
    }
}
