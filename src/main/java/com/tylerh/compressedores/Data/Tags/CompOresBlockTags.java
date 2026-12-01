package com.tylerh.compressedores.Data.Tags;

import com.tylerh.compressedores.Util.EnumLevel;
import com.tylerh.compressedores.Util.ModInfo;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class CompOresBlockTags extends BlockTagsProvider
{
    public CompOresBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider)
    {
        super(output, lookupProvider, ModInfo.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries)
    {
        for(EnumLevel level : EnumLevel.values())
        {
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.amethystBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.andesiteBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.basaltBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.blackstoneBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.calciteBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.clayBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.coalBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.cobbleBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.deepslateCobbleBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.diamondBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.dioriteBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.dirtBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.emeraldBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.endStoneBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.goldBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.graniteBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.gravelBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.ironBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.lapisBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.netherrackBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.quartzBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.redstoneBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.sandBlocks[level.getMetadata()]).get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.tuffBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.amethystBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.andesiteBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.basaltBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.blackstoneBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.calciteBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.clayBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.coalBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.cobbleBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.deepslateCobbleBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.diamondBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.dioriteBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.dirtBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.emeraldBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.endStoneBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.goldBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.graniteBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.gravelBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.ironBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.lapisBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.netherrackBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.quartzBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.redstoneBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.sandBlocks[level.getMetadata()]).get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(ModInfo.tuffBlocks[level.getMetadata()]).get());
        }
    }
}
