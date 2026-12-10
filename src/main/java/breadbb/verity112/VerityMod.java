package breadbb.verity112;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod(modid = VerityMod.MODID, name = "is it verity? (Verity block)", version = "1.0",
        acceptedMinecraftVersions = "[1.12.2]")
@Mod.EventBusSubscriber(modid = VerityMod.MODID)
public class VerityMod {
    public static final String MODID = "is_it_verity";

    public static final Block VERITY = new BlockVerity();

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().register(VERITY);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(new ItemBlock(VERITY).setRegistryName(VERITY.getRegistryName()));
    }
}
