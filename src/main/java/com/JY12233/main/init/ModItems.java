package com.JY12233.main.init;

import com.JY12233.main.Tutorial;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

	public static final DeferredRegister<Item> ITEMS =
		DeferredRegister.create(ForgeRegistries.ITEMS, Tutorial.MODID);

	public static void register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}

	public static final RegistryObject<Item> RAW_MATERIAL = ITEMS.register(
		"raw_material",
		() -> new Item(new Item.Properties())
	);

	// 为 raw_material_block 注册对应的物品形式（BlockItem）。
	// 该注册名与方块注册名保持一致，
	@SuppressWarnings("null")
	public static final RegistryObject<Item> RAW_MATERIAL_BLOCK =
		ITEMS.register(
			"raw_material_block",
			// 创建 BlockItem，将其与已注册的方块绑定。
			// ModBlocks.RAW_MATERIAL_BLOCK.get() 获取对应的方块实例，
			// 这样玩家在背包中持有该物品时，才能放置出对应的方块。
			() ->
				new BlockItem(
					ModBlocks.RAW_MATERIAL_BLOCK.get(),
					new Item.Properties()
				)
		);
}
