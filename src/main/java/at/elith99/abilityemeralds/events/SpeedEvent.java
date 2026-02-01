package at.elith99.abilityemeralds.events;

import at.elith99.abilityemeralds.item.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public class SpeedEvent {

    private static final ResourceLocation SPEED_ID = ResourceLocation.tryParse("abilityemeralds:offhand_speed_boost");



    @SubscribeEvent
    public void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();

        if (player.level().isClientSide()) return;

        boolean hasItem = player.getOffhandItem().is(ModItems.SPEED_EMERALD.get());

        var moveAttr = player.getAttribute(Attributes.MOVEMENT_SPEED);
        var flyAttr  = player.getAttribute(Attributes.FLYING_SPEED);

        boolean hasMoveBoost = moveAttr != null && moveAttr.getModifier(SPEED_ID) != null;
        boolean hasFlyBoost  = flyAttr != null && flyAttr.getModifier(SPEED_ID) != null;

        if (hasItem) {
            // MOVEMENT SPEED
            if (moveAttr != null && !hasMoveBoost) {
                moveAttr.addTransientModifier(new AttributeModifier(
                        SPEED_ID,
                        1.0, // ⚠ 30% speed, 1.0 wäre +100%
                        AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                ));
            }

            // FLY SPEED (nur wenn vorhanden!)
            if (flyAttr != null && !hasFlyBoost) {
                flyAttr.addTransientModifier(new AttributeModifier(
                        SPEED_ID,
                        1.0,
                        AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                ));
            }
        } else {
            // entfernen
            if (moveAttr != null && hasMoveBoost) {
                moveAttr.removeModifier(SPEED_ID);
            }
            if (flyAttr != null && hasFlyBoost) {
                flyAttr.removeModifier(SPEED_ID);
            }
        }

        // FakePlayer-Logik (optional)
        if (player.isFakePlayer() && hasItem) {
            player.setDeltaMovement(
                    player.getDeltaMovement().multiply(1.5, 1.0, 1.5)
            );
        }
    }


}
