package breadbb.verity112;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = VerityMod.MODID, value = Side.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        OBJLoader.INSTANCE.addDomain(VerityMod.MODID);
        ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(VerityMod.VERITY), 0,
                new ModelResourceLocation(VerityMod.VERITY.getRegistryName(), "inventory"));
    }
}
