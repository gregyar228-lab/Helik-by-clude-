package com.helimod.network;

import com.helimod.entity.HeliEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Client -> server: "the pilot pressed a fire button" (fireball or arrow). */
public class ShootPacket {
    /** false = fireball (left mouse), true = arrow (right mouse). */
    private final boolean arrow;

    public ShootPacket(boolean arrow) {
        this.arrow = arrow;
    }

    public static void encode(ShootPacket message, FriendlyByteBuf buffer) {
        buffer.writeBoolean(message.arrow);
    }

    public static ShootPacket decode(FriendlyByteBuf buffer) {
        return new ShootPacket(buffer.readBoolean());
    }

    public static void handle(ShootPacket message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            ServerPlayer sender = context.getSender();
            if (sender != null && sender.getVehicle() instanceof HeliEntity heli) {
                if (message.arrow) {
                    heli.fireArrow(sender);
                } else {
                    heli.fire(sender);
                }
            }
        });
        context.setPacketHandled(true);
    }
}
