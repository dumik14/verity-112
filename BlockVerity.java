package breadbb.verity112;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

/** Verity: a yellow smiley sphere. Not a full cube, so light and neighbours' faces pass around it. */
public class BlockVerity extends Block {
    public BlockVerity() {
        super(Material.CLOTH);
        setRegistryName(VerityMod.MODID, "verity");
        setUnlocalizedName(VerityMod.MODID + ".verity");
        setCreativeTab(CreativeTabs.DECORATIONS);
        setHardness(0.5F);
        setSoundType(SoundType.CLOTH);
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    @Override
    public int getLightOpacity(IBlockState state, IBlockAccess world, BlockPos pos) {
        return 0;
    }
}
