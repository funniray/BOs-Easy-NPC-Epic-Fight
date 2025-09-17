package de.markusbordihn.easynpcepicfight;

import de.markusbordihn.easynpcepicfight.client.renderer.ClientRenderer;
import de.markusbordihn.easynpcepicfight.tabs.EasyNPCEpicFightTab;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class EasyNPCEpicFightClient {
    public EasyNPCEpicFightClient(IEventBus modEventBus) {
        EasyNPCEpicFight.log.info(
                "{} Client events ...", de.markusbordihn.easynpc.Constants.LOG_REGISTER_PREFIX);
        modEventBus.addListener(ClientRenderer::registerEntityRenderers);
        EasyNPCEpicFightTab.CREATIVE_TABS.register(modEventBus);
    }
}
