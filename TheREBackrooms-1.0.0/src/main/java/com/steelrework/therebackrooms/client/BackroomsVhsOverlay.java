package com.steelrework.therebackrooms.client;

import com.steelrework.therebackrooms.BackroomsDimensions;
import com.steelrework.therebackrooms.FlowerEyeEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.util.RandomSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Lightweight client-only VHS scanlines and intermittent signal noise. */
@Mod.EventBusSubscriber(modid = "therebackrooms", bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class BackroomsVhsOverlay {
    private static int frame;
    private BackroomsVhsOverlay() {}

    @SubscribeEvent public static void render(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;
        var dimension = mc.level.dimension().location();
        boolean backrooms = dimension.equals(BackroomsDimensions.BACKROOMS.location());
        boolean garden = dimension.equals(BackroomsDimensions.FLOWER_GARDEN.location());
        if (!backrooms && !garden) return;
        var gui = event.getGuiGraphics();
        int w = mc.getWindow().getGuiScaledWidth();
        int h = mc.getWindow().getGuiScaledHeight();
        // Fine scanlines are intentionally subtle so the HUD remains readable.
        for (int y = 1; y < h; y += 4) gui.fill(0, y, w, y + 1, 0x16000000);
        if (++frame % 3 == 0) {
            RandomSource random = RandomSource.create(frame * 971L + mc.player.tickCount);
            int count = backrooms ? 7 : 3;
            for (int i = 0; i < count; i++) {
                int y = random.nextInt(Math.max(1, h));
                int x = random.nextInt(Math.max(1, w));
                int width = Math.min(w - x, 8 + random.nextInt(Math.max(1, w / 5)));
                int alpha = 18 + random.nextInt(35);
                gui.fill(x, y, x + width, Math.min(h, y + 1 + random.nextInt(3)), (alpha << 24) | 0x00DDE8E8);
            }
        }
        if (backrooms && mc.player.tickCount % 240 == 0) gui.fill(0, 0, w, h, 0x10000000);
        int watchers = mc.level.getEntitiesOfClass(FlowerEyeEntity.class, mc.player.getBoundingBox().inflate(20.0D)).size();
        if (watchers >= 3 && frame % 2 == 0) {
            for (int i = 0; i < 10; i++) {
                int y = (frame * 13 + i * 31) % Math.max(1, h);
                gui.fill(0, y, w, Math.min(h, y + 1 + (i % 3)), 0x3AFFFFFF);
            }
        }
    }
}
