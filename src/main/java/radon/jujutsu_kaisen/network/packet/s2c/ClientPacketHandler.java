package radon.jujutsu_kaisen.network.packet.s2c;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import radon.jujutsu_kaisen.capability.data.sorcerer.ISorcererData;
import radon.jujutsu_kaisen.capability.data.sorcerer.SorcererDataHandler;
import radon.jujutsu_kaisen.capability.data.ten_shadows.ITenShadowsData;
import radon.jujutsu_kaisen.capability.data.ten_shadows.TenShadowsDataHandler;
import radon.jujutsu_kaisen.client.ClientWrapper;
import radon.jujutsu_kaisen.client.gui.screen.VeilRodScreen;
import radon.jujutsu_kaisen.menu.BountyMenu;

public class ClientPacketHandler {

    public static void handleResurrection(ResurrectionS2CPacket msg) {
        Minecraft mc = Minecraft.getInstance();
        Level level = mc.level;
        if (level != null) {
            Entity e = level.getEntity(msg.getSrc());
            if (e instanceof LivingEntity living) {
                if (living.isDeadOrDying()) {
                    living.setHealth(msg.getHealth());
                }
                living.deathTime = 0;
            }
        }
    }

    public static void handleSetOverlayMessage(SetOverlayMessageS2CPacket msg) {
        Minecraft.getInstance().gui.setOverlayMessage(msg.getComponent(), msg.isAnimate());
    }

    public static void handleSyncSorcererData(SyncSorcererDataS2CPacket msg) {
        Player player = ClientWrapper.getPlayer();
        if (player != null) {
            ISorcererData cap = player.getCapability(SorcererDataHandler.INSTANCE).resolve().orElse(null);
            if (cap != null) {
                cap.deserializeNBT(msg.getNbt());
            }
        }
    }

    public static void handleSyncTenShadowsData(SyncTenShadowsDataS2CPacket msg) {
        Player player = ClientWrapper.getPlayer();
        if (player != null) {
            ITenShadowsData cap = player.getCapability(TenShadowsDataHandler.INSTANCE).resolve().orElse(null);
            if (cap != null) {
                cap.deserializeNBT(msg.getNbt());
            }
        }
    }

    public static void handleSetCost(SetCostS2CPacket msg) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && mc.player.containerMenu instanceof BountyMenu menu) {
            menu.setCost(msg.getCost());
        }
    }

    public static void handleSetFrequency(SetFrequencyS2CPacket msg) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen instanceof VeilRodScreen screen) {
            screen.setFrequency(msg.getFrequency());
        }
    }
}