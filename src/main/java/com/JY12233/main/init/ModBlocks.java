package com.JY12233.main.init;

import com.JY12233.main.Tutorial;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {

	// 创建一个方块注册器
	public static final DeferredRegister<Block> BLOCKS =
		DeferredRegister.create(ForgeRegistries.BLOCKS, Tutorial.MODID);

	// 将注册器挂载到 Mod 事件总线
	public static void register(IEventBus eventBus) {
		BLOCKS.register(eventBus);
	}

	@SuppressWarnings("null")
	public static final RegistryObject<Block> RAW_MATERIAL_BLOCK =
		BLOCKS.register(
			"raw_material_block",
			// 创建方块实例。
			// 这里通过 copy(Blocks.IRON_BLOCK) 复制铁块的基础属性，
			// 使该方块拥有类似的硬度、抗爆性等行为，
			// 作为当前阶段的简单示例方块使用。
			() ->
				new Block(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)
				)
		);
}
