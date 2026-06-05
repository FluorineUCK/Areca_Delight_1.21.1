package asia.zehao.arecadelight.item;

import asia.zehao.arecadelight.block.BinlangSaplingBlock;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import net.minecraft.core.particles.ParticleTypes;

import java.util.List;

public class TreeFertilizerItem extends Item {
    public TreeFertilizerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);

        if (!level.isClientSide && level instanceof ServerLevel serverLevel) {
            if (state.getBlock() instanceof BinlangSaplingBlock sapling) {
                sapling.advanceTree(serverLevel, pos, state, serverLevel.random, true);

                for (int i = 0; i < 15; i++) {
                    double d0 = serverLevel.random.nextGaussian() * 0.02D;
                    double d1 = serverLevel.random.nextGaussian() * 0.02D;
                    double d2 = serverLevel.random.nextGaussian() * 0.02D;
                    serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                            pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D,
                            1, d0, d1, d2, 0.05D);
                }

                if (context.getPlayer() != null && !context.getPlayer().getAbilities().instabuild) {
                    context.getItemInHand().shrink(1);
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.arecadelight.binlang_fertilizer").withStyle(ChatFormatting.GREEN));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
