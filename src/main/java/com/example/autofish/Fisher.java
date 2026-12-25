package com.example.autofish;

import com.example.autofish.mixin.FishingHookAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.Items;

import java.util.concurrent.ThreadLocalRandom;

public class Fisher {
    private int reelTimer = -1;   // ticks until we reel in, -1 = no bite
    private int recastTimer = -1; // ticks until we cast again, -1 = nothing pending

    public void reset() {
        reelTimer = -1;
        recastTimer = -1;
    }

    public void tick(Minecraft client) {
        LocalPlayer player = client.player;
        Config config = AutoFishClient.config;
        if (!config.enabled || player == null || client.gameMode == null) {
            reset();
            return;
        }
        if (client.isPaused()) return;

        InteractionHand hand = rodHand(player);
        if (hand == null) { // switched away from the rod
            reset();
            return;
        }

        if (recastTimer >= 0) {
            if (recastTimer > 0) {
                recastTimer--;
            } else if (player.fishing == null) {
                client.gameMode.useItem(player, hand);
                recastTimer = -1;
            }
            return;
        }

        FishingHook hook = player.fishing;
        if (hook == null || !((FishingHookAccessor) hook).autofish$isBiting()) {
            reelTimer = -1; // no hook, or the fish got away
            return;
        }

        if (reelTimer < 0) { // fish just bit: pick a random reaction time
            reelTimer = random(config.minDelay, config.maxDelay);
        } else if (reelTimer > 0) {
            reelTimer--;
        } else {
            client.gameMode.useItem(player, hand);
            reelTimer = -1;
            if (config.recast) recastTimer = random(15, 35);
        }
    }

    private static int random(int a, int b) {
        return ThreadLocalRandom.current().nextInt(Math.min(a, b), Math.max(a, b) + 1);
    }

    private static InteractionHand rodHand(LocalPlayer player) {
        if (player.getMainHandItem().is(Items.FISHING_ROD)) return InteractionHand.MAIN_HAND;
        if (player.getOffhandItem().is(Items.FISHING_ROD)) return InteractionHand.OFF_HAND;
        return null;
    }
}
