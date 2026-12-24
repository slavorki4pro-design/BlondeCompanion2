package example.blondecompanion;

import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.AABB;

public class BlondeCompanionClient implements ClientModInitializer {
    public static final ModelLayerLocation COMPANION_LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath("blondecompanion", "blonde_companion"), "main");

    public static int activePlayerCutscene = 0;
    private static int cutsceneCameraTicks = 0;
    private static CameraType savedPerspective = null;
    private static boolean wasInAfkPov = false;

    public static void triggerThirdPersonCutscene(int ticks) {
        Minecraft client = Minecraft.getInstance();
        if (client.options != null) {
            if (cutsceneCameraTicks <= 0) {
                savedPerspective = client.options.getCameraType();
            }
            client.options.setCameraType(CameraType.THIRD_PERSON_FRONT);
            cutsceneCameraTicks = ticks;
            activePlayerCutscene = 1;
        }
    }

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(COMPANION_LAYER, CompanionModel::getTexturedModelData);
        EntityRendererRegistry.register(BlondeCompanionMod.COMPANION, CompanionRenderer::new);
        MenuScreens.register(BlondeCompanionMod.EQUIPMENT_HANDLER_TYPE, CompanionEquipmentScreen::new);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (cutsceneCameraTicks > 0) {
                cutsceneCameraTicks--;
                if (cutsceneCameraTicks == 0) {
                    activePlayerCutscene = 0;
                    if (savedPerspective != null && client.options != null) {
                        client.options.setCameraType(savedPerspective);
                        savedPerspective = null;
                    }
                }
            }
            if (client.player != null && client.level != null) {
                List<CompanionEntity> nearby = client.level.getEntitiesOfClass(
                        CompanionEntity.class,
                        new AABB(client.player.blockPosition()).inflate(12.0D),
                        margo -> margo.isAlive() && margo.getAfkPhoneScene() != 0);
                if (!nearby.isEmpty()) {
                    CompanionEntity margo = nearby.get(0);
                    if (client.getCameraEntity() != margo) {
                        client.setCameraEntity(margo);
                        wasInAfkPov = true;
                    }
                } else if (wasInAfkPov) {
                    client.setCameraEntity(client.player);
                    wasInAfkPov = false;
                }
            }
        });
    }
}
